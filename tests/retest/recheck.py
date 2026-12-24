#!/usr/bin/env python3
"""Right before the drafts are used: which of them does the newest upstream main solve, and does a new upstream issue cover one? Posts nothing.
    recheck.py [--rid RID] [--jobs N] [--feed DIR] [--save]
1. Packs the newest tmyt/dotkt main in the fork's CI (retest.yml), or takes build/upstream/<commit>, which an earlier call left. --feed takes packages as they are.
2. Runs every program of DRAFTS.md with it, several at once, and compares the output with **Expected:** and with the last run (drafts-last.json).
3. Lists every upstream issue and pull request that is newer than the last check, with the drafts that share a word with it, and older ones that
   changed since and share a word. Those are for reading: a shared word is no proof, and no shared word isn't either.
--save writes drafts-last.json. Needs gh, .NET 10, Java, and ilverify in ~/.dotnet/tools or on the PATH for the draft that is about IL only.
Exit 0: every bug is as it was written down and there is nothing new to read. Exit 1: something to look at."""
import argparse, concurrent.futures as cf, datetime, json, re, shutil, subprocess, sys, time
from pathlib import Path
HERE = Path(__file__).resolve().parent; ROOT = HERE.parent.parent; LAST = HERE / "drafts-last.json"; UPSTREAM, FORK, REF = "tmyt/dotkt", "BierDav/dotkt", "clr/retest-0.9.41"
a = argparse.ArgumentParser(); a.add_argument("--rid", default="osx-arm64" if sys.platform == "darwin" else "linux-x64"); a.add_argument("--jobs", default="5"); a.add_argument("--feed"); a.add_argument("--save", action="store_true"); a = a.parse_args()
# Words of each draft: what a report of the same bug would probably contain.
WORDS = {1: r"sorted\b|maxOf|binarySearch|culture|string (order|compar)", 2: r"narrow|Long\?|covariant", 3: r"IndexOutOfBounds|ArgumentOutOfRange", 4: r"references? .*equal|removeListener|callable reference equality",
    5: r"reified", 6: r"Comparable<\*>|smart.?cast", 7: r"ConcurrentModification|while iterat", 8: r"function (type|object).*generic|implements a function", 9: r"\bin a range|rangeTo|ClosedRange|in 1\.\.", 10: r"unused.*param|suspend lambda.*param",
    11: r"TypeAccess|MethodAccess|private nested", 12: r"default (argument|value|expression)", 13: r"CharSequence", 14: r"\bremove\b", 15: r"InvalidProgram|ignore.*result", 16: r"reassign|assigned again|local function", 17: r"\.name\b|KFunction|KCallable",
    18: r"MutableEntry|Map\.Entry", 19: r"T : Int\?|nullable (upper )?bound", 20: r"ThreadLocal|safe.call", 21: r"Function<\*>", 22: r"dictionary", 23: r"NativeAOT|\bAOT\b|trim", 24: r"ArrayList<|nested (list|generic)|list of lists",
    25: r"splice|crossinline", 26: r"crossinline|unresolved CIR type", 27: r"Flow\b.*map|nullable.*generic class", 28: r"vararg|overload", 29: r"local function|undeclared local|::", 30: r"\bcatch\b|undeclared local", 31: r"CLR Property shape|narrow",
    32: r"MutableSet|\bremove\b", 33: r"AbstractList", 34: r"Array\(|suspend.*array", 35: r"object expression|anonymous (object|impl)|dotkt\$obj", 36: r"crossinline", 37: r"do.?while|\bbreak\b", 38: r"stackBuffer|StackBuffer", 39: r"multiplatform|expect\b|actual class",
    40: r"JvmName", 41: r"local function|Duplicate local", 42: r"StackUnexpected|ILVerify.*field|public field", 43: r"MutableList<\*>|removeLast|asReversed|MakeGenericMethod", 44: r"CharSequence"}

def gh(*args):
    r = subprocess.run(["gh", *args], capture_output=True, text=True)
    if r.returncode: raise SystemExit(f"gh {' '.join(args)}: {r.stderr.strip()[:400]}")
    return r.stdout.strip()

def feed(sha):
    target = ROOT / "build/upstream" / sha[:9]
    if not list(target.glob("DotKt.Toolchain.*.nupkg")):
        known = {r["databaseId"] for r in json.loads(gh("run", "list", "-R", FORK, "-w", "retest.yml", "-L", "5", "--json", "databaseId"))}
        gh("workflow", "run", "retest.yml", "-R", FORK, "--ref", REF, "-f", "upstream_ref=main", "-f", "only=^20-")
        run = None
        while not run: time.sleep(5); run = next((r["databaseId"] for r in json.loads(gh("run", "list", "-R", FORK, "-w", "retest.yml", "-L", "5", "--json", "databaseId")) if r["databaseId"] not in known), None)
        print(f"packing {sha[:9]}: https://github.com/{FORK}/actions/runs/{run}", flush=True)
        while (job := next((j for j in json.loads(gh("run", "view", str(run), "-R", FORK, "--json", "jobs"))["jobs"] if j["name"] == "pack-main"), {})).get("status") != "completed": time.sleep(15)
        if job["conclusion"] != "success": raise SystemExit(f"upstream main {sha[:9]} can't be packed, see the run")
        shutil.rmtree(target, ignore_errors=True); gh("run", "download", str(run), "-R", FORK, "-n", "upstream-feed", "-D", str(target))
    return target

def packed(directory):   # the commit that the packages name, and their version
    f = next(directory.glob("DotKt.Toolchain.*.nupkg")); spec = subprocess.run(["unzip", "-p", str(f), "*.nuspec"], capture_output=True, text=True).stdout
    return re.search(r'commit="([0-9a-f]+)"', spec).group(1), re.fullmatch(r"DotKt\.Toolchain\.(.+)\.nupkg", f.name).group(1)

def expected():
    for part in re.split(r"(?m)^(?=## \d+\. )", (HERE / "DRAFTS.md").read_text())[1:]:
        number, title = re.match(r"## (\d+)\. (.*)", part).groups()
        for i, line in enumerate(re.findall(r"(?m)^\*\*Expected:\*\* (.*)$", part), 1): yield number + (f".{i}" if i > 1 else ""), title, re.findall(r"`([^`]*)`", line), "ILVerify" in line

def il_errors(app):
    tool = shutil.which("ilverify") or Path.home() / ".dotnet/tools/ilverify"; listed = subprocess.run(["dotnet", "--list-runtimes"], capture_output=True, text=True).stdout
    version, where = re.findall(r"Microsoft\.NETCore\.App (10\.\S+) \[(.*)\]", listed)[-1]
    text = subprocess.run([str(tool), str(app / "app.dll"), "-r", f"{where}/{version}/*.dll", "-r", f"{app}/*.dll"], capture_output=True, text=True).stdout
    if "Verified" not in text and "Error(s)" not in text: raise SystemExit(f"ilverify said nothing usable: {text[:300]}")
    return "Error(s)" in text

def plain(text): return re.sub(r"(?<![\w.>])/[^\s:;,)'\"]*/|:line \d+|0x[0-9a-f]+|\b[0-9a-f]{32}\b", "", text).strip()   # without module ids and the folders of this computer

def verdict(number, text, right, il, before, out):
    lines = text.split("NativeAOT: ", 1)[-1].strip().splitlines()
    if il: return "as written" if lines == right and il_errors(out / number / "bin") else "SOLVED" if lines == right else "ANOTHER RESULT"
    if lines == right or (right == ["ConcurrentModificationException"] and right[0] in text): return "SOLVED"
    return "as written" if before is None or plain(before) == plain(text) else "ANOTHER RESULT"

def issues(last):
    out = []
    for line in gh("api", "--paginate", f"repos/{UPSTREAM}/issues?state=all&since={last['time']}&per_page=100", "-q", '.[]|[.number,.state,(.pull_request!=null),.title,.body//""]|@json').splitlines():
        number, state, pull, title, body = json.loads(line); hits = [n for n, w in WORDS.items() if re.search(w, title + "\n" + body, re.I)]
        if number > last["issue"] or hits: out.append((number, state, "PR" if pull else "issue", title, hits, number > last["issue"]))
    return sorted(out, reverse=True)

last = json.loads(LAST.read_text()) if LAST.exists() else {"commit": "", "issue": 0, "time": "2026-12-23T00:00:00Z", "outputs": {}}
now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"); started = time.time()
with cf.ThreadPoolExecutor() as pool:
    listed = pool.submit(issues, last); directory = Path(a.feed).resolve() if a.feed else feed(gh("api", f"repos/{UPSTREAM}/commits/main", "-q", ".sha")); listed = listed.result()
commit, version = packed(directory); out = ROOT / "build/recheck" / commit[:9]; shutil.rmtree(out, ignore_errors=True); out.mkdir(parents=True)
subprocess.run([sys.executable, str(HERE / "drafts.py"), version, "--feed", str(directory), "--rid", a.rid, "--jobs", a.jobs, "--out", str(out), "--json", str(out / "outputs.json")], check=True, stdout=(out / "drafts.txt").open("w"))
outputs = json.loads((out / "outputs.json").read_text()); looks = 0; counts = {}
print(f"upstream main {commit[:9]}, last check {last['commit'][:9] or 'none'}")
for number, title, right, il in expected():
    v = verdict(number, outputs[number], right, il, last["outputs"].get(number), out / f"{version}-feed"); counts[v] = counts.get(v, 0) + 1
    if v != "as written": looks += 1; print(f"  {number}: {v}: {title}\n      " + "\n      ".join(outputs[number].splitlines()[:4]))
print("programs: " + ", ".join(f"{n} {v}" for v, n in counts.items()))
newest = int(gh("api", f"repos/{UPSTREAM}/issues?state=all&per_page=1", "-q", ".[0].number"))
for number, state, kind, title, hits, new in listed: looks += 1; print(f"  {'new' if new else 'changed'} {kind} #{number} ({state}) {title}" + (f"  -> compare with {', '.join(map(str, hits))}" if hits else ""))
if not listed: print("  no new upstream issue or pull request")
main = gh("api", f"repos/{UPSTREAM}/commits/main", "-q", ".sha")
if main != commit: looks += 1; print(f"  main is at {main[:9]} now, so run this again")
if a.save: LAST.write_text(json.dumps({"commit": commit, "issue": newest, "time": now, "outputs": {k: plain(v) for k, v in outputs.items()}}, indent=1) + "\n")
print(f"{time.time() - started:.0f} s"); sys.exit(looks > 0)
