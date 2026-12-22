#!/usr/bin/env python3
"""Rebuild clr/patched-0.9.41 from the current heads of the branches in branches.txt.

usage: build.py [--build N] [--push]

Merges into a new worktree beside this checkout and leaves it there. --push sets the versions of the library
branches, pushes everything and thereby starts the gate and, if it succeeds, the release. The build number
defaults to the one after the last tag. Earlier builds stay in the history of the branch, so it never needs a
forced push.
"""
import argparse, pathlib, re, subprocess, sys, tempfile

BASE = "v0.9.41"
TARGET = "clr/patched-0.9.41"
PACKAGING = "clr/patched-packaging"
TAG_PREFIX = "patched-0.9.42-bierdav."
COUNTS = "tests/run-nunit-tests.sh"
COUNT_LINE = re.compile(r'(?m)^(\t\["(tests/[^"]+)"\]=)(\d+)$')
VERSION = re.compile(r"\bbierdav\.\d+\b")
LIBRARIES = ("atomicfu", "coroutines", "compose", "serialization")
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


def apply_decisions(ours, base, theirs):
    """Resolve conflicts that resolutions.txt decides. A decision fits only the exact conflict it was made for."""
    text, _ = merge_text(ours, base, theirs)
    recorded = RESOLUTIONS.read_text()
    decisions = {match.groups(): recorded[match.end():recorded.index("%%%%%%%\n", match.end())]
                 for match in HUNK.finditer(recorded)}
    if any(match.groups() not in decisions for match in HUNK.finditer(text)):
        return None
    return HUNK.sub(lambda match: decisions[match.groups()], text)


def merge(tree, branch):
    head = f"origin/{branch}"
    base = git("merge-base", "HEAD", head, cwd=tree).strip()
    git("merge", "--no-ff", "--no-commit", head, cwd=tree, check=False)
    conflicts = set(git("diff", "--name-only", "--diff-filter=U", cwd=tree).split())
    for path in sorted(conflicts | {COUNTS}):
        versions = [git("show", f"{commit}:{path}", cwd=tree) for commit in ("HEAD", base, head)]
        if path == COUNTS:
            text = merge_counts(*versions)
        elif path.startswith("tests/") and path.endswith(".kt"):
            text = keep_both_insertions(*versions)
        else:
            text = apply_decisions(*versions)
        if text is None:
            sys.exit(f"{branch}: {path} needs a decision; the merge is open in {tree}")
        pathlib.Path(tree, path).write_text(text)
        git("add", path, cwd=tree)
    if not pathlib.Path(git("rev-parse", "--absolute-git-dir", cwd=tree).strip(), "MERGE_HEAD").exists():
        sys.exit(f"{branch} did not start a merge")
    commit = git("rev-parse", "--short", head).strip()
    git("commit", "-q", "-m", f"Merge {branch} at {commit}{TRAILER}", cwd=tree)
    print(f"merged {branch} at {commit}" + (f", resolved {', '.join(sorted(conflicts))}" if conflicts else ""))


def set_version(tree, number):
    """Every version of ours ends in bierdav.<number>, here and in the libraries."""
    changed = []
    for path in git("grep", "-lE", r"bierdav\.[0-9]", cwd=tree).split():
        file = pathlib.Path(tree, path)
        text = file.read_text()
        if (new := VERSION.sub(f"bierdav.{number}", text)) != text:
            file.write_text(new)
            changed.append(path)
    if changed:
        git("add", *changed, cwd=tree)


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--build", type=int)
    parser.add_argument("--push", action="store_true")
    options = parser.parse_args()
    git("fetch", "-q", "--tags", "origin")
    used = [int(tag.removeprefix(TAG_PREFIX)) for tag in git("tag", "-l", TAG_PREFIX + "*").split()]
    number = options.build or max(used, default=0) + 1
    if number in used:
        sys.exit(f"build {number} exists")
    listed = git("show", f"origin/{PACKAGING}:eng/patched/branches.txt").splitlines()
    branches = [line.strip() for line in listed if line.strip() and not line.startswith("#")]

    tree = HERE.parent / f"build-{number}"
    git("worktree", "add", "-q", "--detach", str(tree), BASE)
    for branch in branches:
        merge(tree, branch)

    remote = git("remote", "get-url", "origin").strip()
    commits = {}
    for library in LIBRARIES if options.push else ():
        clone = pathlib.Path(tempfile.mkdtemp(), library)
        git("clone", "-q", "--depth", "1", "-b", "clr/patched", remote.replace("/dotkt", f"/dotktx.{library}"), str(clone))
        set_version(clone, number)
        git("commit", "-q", "--allow-empty", "-m", f"Build with DotKt 0.9.42-bierdav.{number}{TRAILER}", cwd=clone)
        git("push", "-q", "origin", "HEAD:clr/patched", cwd=clone)
        commits[library] = git("rev-parse", "HEAD", cwd=clone).strip()
        print(f"{library} at {commits[library]}")
    pins = tree / "eng/patched/libraries.txt"
    pins.write_text(re.sub(r"(?m)^(\w+) \S+$", lambda m: f"{m[1]} {commits.get(m[1], '-')}", pins.read_text()))
    set_version(tree, number)
    git("add", "eng/patched/libraries.txt", cwd=tree)
    git("commit", "-q", "--allow-empty", "-m", f"Set the version to 0.9.42-bierdav.{number}{TRAILER}", cwd=tree)
    if git("rev-parse", "-q", "--verify", f"origin/{TARGET}", check=False).returncode == 0:
        git("merge", "-q", "-s", "ours", "-m", f"Supersede the previous build{TRAILER}", f"origin/{TARGET}", cwd=tree)
    print(f"build {number}: {git('rev-parse', 'HEAD', cwd=tree).strip()} in {tree}")
    if options.push:
        tag = f"{TAG_PREFIX}{number}"
        git("tag", "-a", tag, "-m", f"DotKt 0.9.42-bierdav.{number}", cwd=tree)
        git("push", "-q", "--atomic", "origin", f"HEAD:refs/heads/{TARGET}", f"refs/tags/{tag}", cwd=tree)


main()
