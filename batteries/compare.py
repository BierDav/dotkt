"""compare.py <program>: is a result of the fixes worse than that of the base? Exit 1 if so."""
import pathlib, sys
name = sys.argv[1]; root = pathlib.Path(__file__).parent; work = root / "work"
ALIASES = {"InvalidOperationException": "IllegalStateException", "NullReferenceException": "NullPointerException", "<True>": "<true>", "<False>": "<false>"}
SEPARATOR = " = " if name.startswith("conditional") else ": "
def read(path):
    result = {}
    if not path.exists(): return result
    for line in path.read_text(errors="replace").splitlines():
        if name.startswith("conditional"):
            for a, b in ALIASES.items(): line = line.replace(a, b)
        key, found, value = line.partition(SEPARATOR)
        if found: result[key] = value.rstrip()
    return result
base, fixed = (read(work / f"{name}-{side}" / f"{side}.txt") for side in ("base", "fixed"))
reference = next((p for p in (root / name / "jvm.txt", work / f"{name}-jvm.txt") if p.exists()), None)
keys = sorted(base.keys() | fixed.keys())
if reference:
    jvm = read(reference); keys = sorted(set(keys) | jvm.keys())
    right = lambda side, key: side.get(key) == jvm.get(key)
    wrong = [sum(not right(side, key) for key in keys) for side in (base, fixed)]
    worse = [key for key in keys if right(base, key) and not right(fixed, key)]
    better = sum(right(fixed, key) and not right(base, key) for key in keys)
    print(f"{name}: {len(keys)} results, unlike Kotlin/JVM: base {wrong[0]}, fixed {wrong[1]}; better {better}, WORSE {len(worse)}" + ("" if base else "; the base does not build"))
    for key in [key for key in keys if not right(fixed, key)][:15]: print("  unlike JVM", key, "|", str(jvm.get(key))[:120], "->", str(fixed.get(key))[:120])
else:
    bad = lambda value: value is None or value.startswith("THROWS")
    good = lambda value: value is not None and (value == "True" or value.startswith("ok"))
    differ = [key for key in keys if base.get(key) != fixed.get(key)]
    worse = [k for k in differ if bad(fixed.get(k)) and not bad(base.get(k)) or good(base.get(k)) and not good(fixed.get(k))]
    better = [k for k in differ if k not in worse and (bad(base.get(k)) or good(fixed.get(k)))]
    other = [k for k in differ if k not in worse and k not in better]
    print(f"{name}: {len(keys)} results; better {len(better)}, other {len(other)}, WORSE {len(worse)}")
    for k in other[:20]: print("  other", k, "|", str(base.get(k))[:70], "->", str(fixed.get(k))[:70])
for k in worse[:25]: print("  WORSE", k, "|", str(base.get(k))[:120], "->", str(fixed.get(k))[:120])
sys.exit(1 if worse or not fixed else 0)
