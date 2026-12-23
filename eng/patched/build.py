#!/usr/bin/env python3
"""Rebuild the patched branch from the current heads of the branches in branches.txt.

usage: build.py [--base TAG] [--without BRANCH ...] [--build N] [--push]

Merges into a new worktree beside this checkout and leaves it there. The version, the target branch and the tag
follow from the version of the base. --push pushes the library branches and the result, and thereby starts the gate
and, if it succeeds, the release. The build number defaults to the one after the last tag. Earlier builds stay in the
history of the branch, so it never needs a forced push.
"""
import argparse, concurrent.futures, pathlib, re, subprocess, sys, tempfile

UPSTREAM = "https://github.com/tmyt/"
PACKAGING = "clr/patched-packaging"
COUNTS = "tests/run-nunit-tests.sh"
COUNT_LINE = re.compile(r'(?m)^(\t\["(tests/[^"]+)"\]=)(\d+)$')
# The one property that holds a library's own version.
LIBRARY_VERSION = re.compile(r"(<(?:Version|DotKtXComposeVersion|DotKtXSerializationVersion)>)(\d+\.\d+\.\d+)(?=[+<])")
TRAILER = "\n\nCo-Authored-By: Claude Opus 5.6 <noreply@anthropic.com>"
HERE = pathlib.Path(__file__).resolve().parents[2]
HUNK = re.compile(r"(?ms)^<<<<<<< [^\n]*\n(.*?)^\|\|\|\|\|\|\| [^\n]*\n(.*?)^=======\n(.*?)^>>>>>>> [^\n]*\n")
RESOLUTIONS = pathlib.Path(__file__).with_name("resolutions.txt")


def git(*args, cwd=HERE, check=True):
    result = subprocess.run(["git", *args], cwd=cwd, capture_output=True, text=True)
    if check and result.returncode:
        sys.exit(f"git {' '.join(args)} failed in {cwd}:\n{result.stdout}{result.stderr}")
    return result.stdout if check else result


def merge_text(ours, base, theirs):
    """Three-way merge; returns the text and the number of conflicts."""
    with tempfile.TemporaryDirectory() as directory:
        paths = []
        for name, text in (("ours", ours), ("base", base), ("theirs", theirs)):
            paths.append(pathlib.Path(directory, name))
            paths[-1].write_text(text)
        result = subprocess.run(["git", "merge-file", "-p", "--diff3", "--diff-algorithm=histogram", *map(str, paths)],
                                capture_output=True, text=True)
        return result.stdout, result.returncode


def merge_counts(ours, base, theirs):
    """Every branch raises the expected test counts from its own base, so the increases add up. Git alone
    would also accept two equal increases as one."""
    def counts(text):
        return {name: int(value) for _, name, value in COUNT_LINE.findall(text)}
    have, was, want = counts(ours), counts(base), counts(theirs)
    text, conflicts = merge_text(*(COUNT_LINE.sub(r"\g<1>0", version) for version in (ours, base, theirs)))
    if conflicts:
        return None
    return COUNT_LINE.sub(lambda m: f"{m[1]}{have.get(m[2], 0) + want.get(m[2], 0) - was.get(m[2], 0)}", text)


def keep_both_insertions(ours, base, theirs):
    """Resolve conflicts in which both sides only insert at the same place."""
    text, _ = merge_text(ours, base, theirs)
    if any(match[2] for match in HUNK.finditer(text)):
        return None
    return HUNK.sub(lambda match: match[1] + match[3], text)


def apply_decisions(notes, ours, base, theirs):
    """Resolve conflicts that resolutions.txt decides. A decision fits only the exact conflict it was made for."""
    text, _ = merge_text(ours, base, theirs)
    recorded = RESOLUTIONS.read_text()
    decisions, note = {}, ""
    for match in HUNK.finditer(recorded):
        note = ([*re.findall(r"(?ms)^Note: (.*?)\n\n", recorded[:match.start()])] or [note])[-1]
        decisions[match.groups()] = recorded[match.end():recorded.index("%%%%%%%\n", match.end())], note
    hunks = [match.groups() for match in HUNK.finditer(text)]
    if any(hunk not in decisions for hunk in hunks):
        return None
    notes.extend(note for hunk in hunks if (note := decisions[hunk][1]) not in notes)
    return HUNK.sub(lambda match: decisions[match.groups()][0], text)


def merge(tree, branch, pinned):
    head = pinned or f"origin/{branch}"
    newer = git("log", "--format=%h", f"{head}..origin/{branch}").split()
    if git("merge-base", "--is-ancestor", head, f"origin/{branch}", check=False).returncode:
        sys.exit(f"{branch} does not contain {head}")
    base = git("merge-base", "HEAD", head, cwd=tree).strip()
    git("merge", "--no-ff", "--no-commit", head, cwd=tree, check=False)
    notes = []
    conflicts = set(git("diff", "--name-only", "--diff-filter=U", cwd=tree).split())
    for path in sorted(conflicts | {COUNTS}):
        versions = [git("show", f"{commit}:{path}", cwd=tree) for commit in ("HEAD", base, head)]
        if path == COUNTS:
            text = merge_counts(*versions)
        elif path.startswith("tests/") and path.endswith(".kt"):
            text = keep_both_insertions(*versions)
        else:
            text = apply_decisions(notes, *versions)
        if text is None:
            sys.exit(f"{branch}: {path} needs a decision; the merge is open in {tree}")
        pathlib.Path(tree, path).write_text(text)
        git("add", path, cwd=tree)
    if not pathlib.Path(git("rev-parse", "--absolute-git-dir", cwd=tree).strip(), "MERGE_HEAD").exists():
        sys.exit(f"{branch} did not start a merge")
    commit = git("rev-parse", "--short", head).strip()
    git("commit", "-q", "-m", "\n\n".join([f"Merge {branch} at {commit}", *notes]) + TRAILER, cwd=tree)
    print(f"merged {branch} at {commit}" + (f", resolved {', '.join(sorted(conflicts))}" if conflicts else "")
          + (f" -- NOT its head: {len(newer)} newer, up to {newer[0]}" if newer else ""))


def next_version(version, number):
    major, minor, patch = version.split(".")
    return f"{major}.{minor}.{int(patch) + 1}-bierdav.{number}"


def replace(tree, path, pattern, new, count=1):
    file = pathlib.Path(tree, path)
    text, found = re.subn(pattern, new, file.read_text())
    if found != count:
        sys.exit(f"{path}: expected {count} of {pattern}, found {found}")
    file.write_text(text)
    git("add", path, cwd=tree)


def clone_library(library):
    clone = pathlib.Path(tempfile.mkdtemp(), library)
    remote = git("remote", "get-url", "origin").strip().replace("/dotkt", f"/dotktx.{library}")
    git("clone", "-q", "--filter=blob:none", "-b", "clr/patched", remote, str(clone))
    git("fetch", "-q", f"{UPSTREAM}dotktx.{library}.git", "main", cwd=clone)
    return clone


def patch_library(clone, library, upstream, number, sdk, versions):
    """Commit tmyt's release with our versions and feed onto clr/patched."""
    git("checkout", "-q", "--detach", upstream, cwd=clone)
    projects = [path for path in git("ls-files", cwd=clone).split()
                if path == "Directory.Build.props" or path.startswith("src/") and path.endswith(".ktproj")]
    owner = [path for path in projects if LIBRARY_VERSION.search((clone / path).read_text())]
    if len(owner) != 1:
        sys.exit(f"{library}: its version is in {owner}")
    old = LIBRARY_VERSION.search((clone / owner[0]).read_text())[2]
    versions[library] = old, next_version(old, number)
    replace(clone, owner[0], LIBRARY_VERSION, rf"\g<1>{versions[library][1]}")
    # Exact pins on the libraries built before this one.
    for name, package in (("atomicfu", "AtomicFU"), ("coroutines", "Coroutines")):
        for path in projects:
            pin = rf'(DotKtX{package}Version>|"DotKtX\.{package}" Version=")\[[\d.]+\]'
            if name != library and re.search(pin, (clone / path).read_text()):
                replace(clone, path, pin, rf"\g<1>[{versions[name][1]}]")
    replace(clone, "global.json", r'("DotKt\.Sdk(?:\.Mpp)?": ")[^"]+', rf"\g<1>{sdk}", 2)
    replace(clone, "NuGet.config", r"( *)<clear />\n", r'\g<0>\g<1><add key="patched" value="patched-feed" />\n')
    smoke = "tests/package-smoke/NuGet.config"
    if (clone / smoke).exists():
        # The packages of upstream's feed that this library uses come from ours.
        mapped = re.search(r'(?s)<packageSource key="dotkt-remote">.*?</packageSource>', (clone / smoke).read_text())[0]
        replace(clone, smoke, r'( *)<add key="dotkt-remote"', r'\1<add key="patched" value="../../patched-feed" />\n\g<0>')
        replace(clone, smoke, r'( *)<packageSource key="dotkt-remote">',
                lambda match: match[1] + mapped.replace("dotkt-remote", "patched") + "\n" + match[0])
    git("commit", "-q", "-m", f"Build with DotKt {sdk}{TRAILER}", cwd=clone)
    git("merge", "-q", "-s", "ours", "-m", f"Supersede the previous build{TRAILER}", "origin/clr/patched", cwd=clone)


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--base", help="instead of the base in branches.txt")
    parser.add_argument("--without", nargs="*", default=[], metavar="BRANCH", help="leave out these branches")
    parser.add_argument("--build", type=int)
    parser.add_argument("--push", action="store_true")
    options = parser.parse_args()
    git("fetch", "-q", "--tags", "origin")
    listed = [line.split() for line in git("show", f"origin/{PACKAGING}:eng/patched/branches.txt").splitlines()
              if line.strip() and not line.startswith("#")]
    base = options.base or next(words[1] for words in listed if words[0] == "base")
    pins = {words[0]: words[1] for words in listed if words[0] != "base" and len(words) > 1}
    branches = [words[0] for words in listed if words[0] != "base"]
    if unknown := set(options.without) - set(branches):
        sys.exit(f"not in branches.txt: {', '.join(unknown)}")
    branches = [branch for branch in branches if branch not in options.without]
    for branch in branches:
        for other in options.without:
            if not git("merge-base", "--is-ancestor", f"origin/{other}", f"origin/{branch}", check=False).returncode:
                sys.exit(f"{branch} is stacked on {other}; leave out both, or rebase it first")
    if git("rev-parse", "-q", "--verify", f"{base}^{{commit}}", check=False).returncode:
        git("fetch", "-q", "--no-tags", f"{UPSTREAM}dotkt.git", f"refs/tags/{base}:refs/tags/{base}")
    props = git("show", f"{base}:packaging/DotKt.Versions.props")
    released = re.search(r"<DotKtVersionPrefix>([\d.]+)<", props)[1]
    if "<DotKtVersionSuffix></" not in props:
        sys.exit(f"{base} is a pre-release; a build on it would sort above the release")
    target = f"clr/patched-{released}"
    # Counted across all bases: consumers select the packages of a build by its number.
    used = [int(tag.rpartition(".")[2]) for tag in git("tag", "-l", "patched-*-bierdav.*").split()]
    number = options.build or max(used, default=0) + 1
    if number in used:
        sys.exit(f"build {number} exists")
    sdk = next_version(released, number)

    tree = HERE.parent / f"build-{sdk}"
    git("worktree", "add", "-q", "--detach", str(tree), base)
    for branch in branches:
        merge(tree, branch, pins.get(branch))

    core, suffix = sdk.split("-")
    old = re.escape(released)
    replace(tree, "packaging/DotKt.Versions.props", rf"(<DotKtVersionPrefix>){old}", rf"\g<1>{core}")
    replace(tree, "packaging/DotKt.Versions.props", r"<DotKtVersionSuffix>", rf"\g<0>{suffix}")
    for name in ("DotKt.Sdk", "DotKt.Sdk.Mpp"):
        replace(tree, f"packaging/{name}/Sdk/Sdk.props", rf"(<DotKtVersion Condition[^>]*>){old}", rf"\g<1>{sdk}")
    replace(tree, "global.json", rf'("DotKt\.Sdk(?:\.Mpp)?": "){old}', rf"\g<1>{sdk}", 2)
    replace(tree, "README.md", rf"(DotKt\.Sdk/){old}", rf"\g<1>{sdk}")
    replace(tree, "docs/user/getting-started.md", rf"(DotKt\.(?:Sdk/|Templates@)){old}", rf"\g<1>{sdk}", 2)

    versions = {"sdk": (released, sdk)}
    sources = tree / "eng/patched/libraries.txt"
    libraries = re.findall(r"(?m)^(\w+) ([0-9a-f]{40}) -$", sources.read_text())
    with concurrent.futures.ThreadPoolExecutor() as pool:
        clones = dict(zip(dict(libraries), pool.map(clone_library, dict(libraries))))
    for library, upstream in libraries:
        patch_library(clones[library], library, upstream, number, sdk, versions)
        commit = git("rev-parse", "HEAD", cwd=clones[library]).strip()
        replace(tree, "eng/patched/libraries.txt", rf"(?m)^({library} \w+) -$", rf"\g<1> {commit}")
        print(f"{library} {versions[library][1]} at {commit} in {clones[library]}")
    for path in ("README.md", "consumer/consumer.ktproj", "consumer/global.json"):
        file = tree / "eng/patched" / path
        text = file.read_text().replace("@branch@", target).replace("@build@", str(number))
        for name, (published, ours) in versions.items():
            text = text.replace(f"@{name}@", ours).replace(f"@{name}-published@", published)
        file.write_text(text)
        git("add", f"eng/patched/{path}", cwd=tree)
    git("commit", "-q", "-m", f"Set the version to {sdk}{TRAILER}", cwd=tree)
    if not git("rev-parse", "-q", "--verify", f"origin/{target}", check=False).returncode:
        git("merge", "-q", "-s", "ours", "-m", f"Supersede the previous build{TRAILER}", f"origin/{target}", cwd=tree)
    print(f"{sdk}: {git('rev-parse', 'HEAD', cwd=tree).strip()} in {tree}")
    if options.push:
        for clone in clones.values():
            git("push", "-q", "origin", "HEAD:refs/heads/clr/patched", cwd=clone)
        git("tag", "-a", f"patched-{sdk}", "-m", f"DotKt {sdk}", cwd=tree)
        git("push", "-q", "--atomic", "origin", f"HEAD:refs/heads/{target}", f"refs/tags/patched-{sdk}", cwd=tree)


if __name__ == "__main__":
    main()
