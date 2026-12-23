#!/usr/bin/env python3
"""Runs the programs in DRAFTS.md exactly as they are written there, and prints what each one says.
    drafts.py <sdk version> [--feed DIR] [--jvm KOTLIN_HOME] [--only REGEX] [--out DIR] [--jobs N] [--json FILE]
A section starts with `## <number>. `. Every Kotlin block with a main function is a program, called 3, 3.2, 3.3 in section 3. A line `// lib/Name.kt` or
`// net/Name.cs` starts a file of a Kotlin or a C# library, `// common/Name.kt` one of the common code of a multiplatform project. `<!-- Package: X 1.0 -->` (`*` for DotKtX.Coroutines) and
`<!-- NativeAOT -->` in the section say what else its programs need. The expected outputs in the file are compared by eye, or with --jvm.
--feed takes DotKt.* from a directory, for packages of an unreleased commit. --jvm also runs them on the JVM, where that is possible.
--json writes {program: output}; recheck.py reads it."""
import argparse, concurrent.futures as cf, json, os, re, shutil, subprocess, sys
from pathlib import Path
HERE = Path(__file__).resolve().parent
a = argparse.ArgumentParser(); a.add_argument("sdk"); a.add_argument("--feed"); a.add_argument("--jvm"); a.add_argument("--only", default=".*"); a.add_argument("--out", default="build/drafts")
a.add_argument("--jobs", type=int, default=4); a.add_argument("--file", default=str(HERE / "DRAFTS.md")); a.add_argument("--rid", default="linux-x64"); a.add_argument("--json"); a = a.parse_args()
OUT = Path(a.out).resolve() / (a.sdk + ("-feed" if a.feed else "")); OUT.mkdir(parents=True, exist_ok=True)
ENV = {**os.environ, "MSBUILDDISABLENODEREUSE": "1", "DOTNET_NOLOGO": "1", "DOTNET_CLI_TELEMETRY_OPTOUT": "1"}
if a.feed: ENV["NUGET_PACKAGES"] = str(OUT / "packages")   # a packed SDK can reuse the number of a released one
local = f'<add key="local" value="{Path(a.feed).resolve()}" />' if a.feed else ""
mapped = '<packageSource key="local"><package pattern="DotKt.*" /></packageSource><packageSource key="dotkt"><package pattern="DotKtX.*" /></packageSource>' if a.feed else '<packageSource key="dotkt"><package pattern="DotKt.*" /><package pattern="DotKtX.*" /></packageSource>'
NUGET = f'<configuration><packageSources><clear />{local}<add key="dotkt" value="https://dotkt.utatane.dev/nuget/index.json" /><add key="nuget.org" value="https://api.nuget.org/v3/index.json" /></packageSources><packageSourceMapping><clear />{mapped}<packageSource key="nuget.org"><package pattern="*" /></packageSource></packageSourceMapping></configuration>'

def sections():
    for part in re.split(r"(?m)^(?=## \d+[a-z]?\. )", Path(a.file).read_text())[1:]:
        number = re.match(r"## (\d+[a-z]?)\.", part).group(1); blocks = [b for b in re.findall(r"(?s)```kotlin\n(.*?)```", part) if re.search(r"(?m)^fun main\(", b)]
        for i, block in enumerate(blocks, 1):
            files, name = {}, "Main.kt"
            for line in block.splitlines():
                if m := re.fullmatch(r"// ((?:lib/|net/|common/)?[\w.]+\.(?:kt|cs))", line): name = m.group(1); continue
                files[name] = files.get(name, "") + line + "\n"
            yield number + (f".{i}" if i > 1 else ""), files, re.findall(r"Package: (\S+) (\S+)", part), "<!-- NativeAOT -->" in part

def run(command, cwd, log=None, seconds=60):
    try: r = subprocess.run(command, cwd=cwd, env=ENV, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, timeout=seconds); text, code = r.stdout, r.returncode
    except subprocess.TimeoutExpired as e: text, code = (e.stdout or b"").decode() + "\nSTOPPED: still running\n", -1
    if log: log.write_text(text)
    return code, text

def clr(number, files, packages, aot):
    d = OUT / number; shutil.rmtree(d, ignore_errors=True); d.mkdir(); (d / "nuget.config").write_text(NUGET); refs = ""
    (d / "global.json").write_text(f'{{"msbuild-sdks": {{"DotKt.Sdk": "{a.sdk}", "DotKt.Sdk.Mpp": "{a.sdk}"}}}}')
    for kind in ("lib", "net"):
        own = {n: t for n, t in files.items() if n.startswith(kind + "/")}
        if not own: continue
        (d / kind).mkdir(); [(d / n).write_text(t) for n, t in own.items()]
        sdk, ext = (f"DotKt.Sdk/{a.sdk}", "ktproj") if kind == "lib" else ("Microsoft.NET.Sdk", "csproj")
        (d / kind / f"{kind}.{ext}").write_text(f'<Project Sdk="{sdk}"><PropertyGroup><TargetFramework>net10.0</TargetFramework></PropertyGroup></Project>'); refs += f'<ProjectReference Include="../{kind}/{kind}.{ext}" />'
    common = any(n.startswith("common/") for n in files); (d / "app/common").mkdir(parents=True); [(d / "app" / n).write_text(t) for n, t in files.items() if "/" not in n or n.startswith("common/")]
    fits = "0.9.16" if a.sdk == "0.9.37" else "0.9.20-beta1" if a.sdk.startswith("0.9.42-beta") else "0.9.19"   # `*`: the DotKtX.Coroutines that this SDK can read
    refs += "".join(f'<PackageReference Include="{p}" Version="{fits if v == "*" else v}" />' for p, v in packages)
    (d / "app/app.ktproj").write_text(f'<Project Sdk="DotKt.Sdk{".Mpp" if common else "/" + a.sdk}"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework></PropertyGroup><ItemGroup>{refs}</ItemGroup></Project>')
    code, text = run(["dotnet", "build", "-c", "Release", "-v", "m", "-o", str(d / "bin")], d / "app", d / "build.log", 400)
    if code:
        errors = sorted({re.sub(r" \[[^]]*proj\]$", "", l).replace(str(d) + "/", "").strip() for l in text.splitlines() if re.search(r"bir2cir: |ilemit: |error", l) and not re.search(r"lowered|collapse|jobs=|MSB3073|\d+ Error|warning", l)})
        return "DOES NOT BUILD\n" + "\n".join(errors[:4])
    if aot:
        h = d / "host"; h.mkdir(); (h / "nuget.config").write_text(NUGET); (h / "Program.cs").write_text("MainKt.main();\n")
        (h / "host.csproj").write_text(f'<Project Sdk="Microsoft.NET.Sdk"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework><PublishAot>true</PublishAot><InvariantGlobalization>true</InvariantGlobalization></PropertyGroup><ItemGroup><Reference Include="{d}/bin/*.dll" /></ItemGroup></Project>')
        code, text = run(["dotnet", "publish", "-c", "Release", "-r", a.rid, "-o", "out"], h, d / "publish.log", 600)
        if code: return "NATIVEAOT DOES NOT BUILD\n" + "\n".join(l for l in text.splitlines() if "error" in l)[:600]
        return "JIT: " + run(["dotnet", str(d / "bin/app.dll")], d)[1] + "NativeAOT: " + run([str(h / "out/host")], d, d / "run.log")[1]
    code, text = run(["dotnet", str(d / "bin/app.dll")], d, d / "run.log", 20)
    return text + (f"exit {code}\n" if code > 0 or code < -1 else "")

def jvm(number, files):
    if any(n.endswith(".cs") or n.startswith("common/") for n in files) or "kotlinx" in "".join(files.values()) or "kotlin.clr" in "".join(files.values()) or "System." in "".join(files.values()): return "(not run)"
    d = OUT.parent / "jvm" / number; shutil.rmtree(d, ignore_errors=True); (d / "lib").mkdir(parents=True); [(d / n).write_text(t) for n, t in files.items()]
    plug = [f"-Xplugin={a.jvm}/lib/kotlinx-serialization-compiler-plugin.jar"] if "Serializable" in "".join(files.values()) else []
    code, text = run([f"{a.jvm}/bin/kotlinc", "-nowarn", "-include-runtime", "-d", "app.jar", *plug, *[n for n in files]], d, None, 200)
    return "KOTLINC: " + text[:500] if code else run(["java", "-cp", "app.jar", "MainKt"], d)[1]

chosen = [s for s in sections() if re.fullmatch(a.only, s[0].split(".")[0])]
def one(s): return s[0], clr(*s), jvm(s[0], s[1]) if a.jvm else None
if a.feed and chosen: first, *rest = chosen
else: first, rest = None, chosen
results = [one(first)] if first else []   # the first one fills the package cache
with cf.ThreadPoolExecutor(a.jobs) as pool: results += pool.map(one, rest)
if a.json: Path(a.json).write_text(json.dumps({n: t for n, t, _ in results}, indent=1))
for number, text, java in results:
    text = "\n".join(text.splitlines()[:9])
    print(f"== {number}" + (": same as the JVM" if java is not None and java.strip() == text.strip() else "")); print("\n".join(l[:420] for l in text.splitlines()))
    if java is not None and java.strip() != text.strip(): print("-- JVM"); print("\n".join(l[:300] for l in java.splitlines()[:6]))
