#!/usr/bin/env bash
# Run map comparisons on ordinary .NET and as NativeAOT programs, every case in its own process.
#   run.sh <sdk|main> <ilc-version> <rid> [feed]
# Needs the .NET SDKs 10 and 11 and Java 21. ilc 11.0.0 traps (dotnet/runtime#136073), 11.0.1 has the fix.
# Exit 1 when a program could not be built or published. A crash of a program is a result and not a failure.
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"; name="$1"; sdk="$1"; ilc="$2"; rid="$3"; feed="${4:-}"
out="$here/../../../build/aot/$name-$ilc-$rid"; rm -rf "$out"; mkdir -p "$out"; out="$(cd "$out" && pwd)"
[[ -n "$feed" ]] && feed="$(cd "$feed" 2>/dev/null && pwd)"
url=https://dotkt.utatane.dev/nuget/index.json; failed=0
# NuGet merges two sources with the same URL, so a released SDK gets both patterns on one source.
patterns='<package pattern="DotKt.*" /><package pattern="DotKtX.*" />'; second=''; second_map=''
if [[ "$sdk" == main ]]; then
	sdk="$(ls "$feed" | sed -nE 's/^DotKt\.Toolchain\.(.*)\.nupkg$/\1/p')"; url="$feed"; export NUGET_PACKAGES="$out/packages"
	patterns='<package pattern="DotKt.*" />'
	second='<add key="dotktx" value="https://dotkt.utatane.dev/nuget/index.json" />'
	second_map='<packageSource key="dotktx"><package pattern="DotKtX.*" /></packageSource>'
fi
echo '{ "sdk": { "version": "11.0.100", "rollForward": "latestFeature" } }' > "$out/global.json"; cd "$out"   # the repository pins .NET 10
[[ "$ilc" == 10.* ]] && tfm=net10.0 || tfm=net11.0
export MSBUILDDISABLENODEREUSE=1 DOTNET_NOLOGO=1 DOTNET_CLI_TELEMETRY_OPTOUT=1 DOTNET_ROLL_FORWARD=LatestMajor
cat > "$out/nuget.config" <<XML
<configuration>
  <packageSources><clear /><add key="dotkt" value="$url" />$second<add key="nuget.org" value="https://api.nuget.org/v3/index.json" /></packageSources>
  <packageSourceMapping><clear />
    <packageSource key="dotkt">$patterns</packageSource>$second_map
    <packageSource key="nuget.org"><package pattern="*" /></packageSource>
  </packageSourceMapping>
</configuration>
XML
host() { # <directory> <item>
	cat > "$1/host.csproj" <<XML
<Project Sdk="Microsoft.NET.Sdk">
  <PropertyGroup><OutputType>Exe</OutputType><TargetFramework>$tfm</TargetFramework><PublishAot>true</PublishAot><RuntimeFrameworkVersion>$ilc</RuntimeFrameworkVersion><InvariantGlobalization>true</InvariantGlobalization></PropertyGroup>
  <ItemGroup>$2<KnownILCompilerPack Update="Microsoft.DotNet.ILCompiler" ILCompilerPackVersion="$ilc" /></ItemGroup>
</Project>
XML
	dotnet publish "$1/host.csproj" -c Release -r "$rid" -o "$1/out" > "$1/publish.log" 2>&1 || { echo "PUBLISH FAILED: $(grep -E 'error' "$1/publish.log" | head -2 | cut -c1-300)"; failed=1; return 1; }
	local used; used="$(grep -oE "runtime\.$rid\.Microsoft\.DotNet\.ILCompiler/[0-9][0-9.]*" "$1/obj/project.assets.json" | sort -u | sed 's|.*/||' | tr '\n' ' ')"
	echo "ilc: $used"; [[ "$used" == "$ilc " ]] || { echo 'WRONG ILC'; failed=1; }
}
one() { # <label> <case> <command...>
	local label="$1" c="$2" o rc; shift 2; o="$("$@" $c 2>/dev/null)"; rc=$?
	printf '%-8s %-20s rc=%-4s %s\n' "$label" "$c" $rc "$(head -1 <<< "$o" | cut -c1-80)"
}
echo "######## DotKt $name, ilc $ilc, $rid"
mkdir -p "$out/csharp"; cp "$here/csharp/Program.cs" "$out/csharp/"
echo "== csharp"; host "$out/csharp" '' && one aot '' "$out/csharp/out/host"
for project in map flow; do
	# DotKtX.Coroutines 0.9.19 cannot be read by the toolchain packed from main, and crashes the ilc of .NET 10.
	[[ $project == flow && ( $name == main || $ilc == 10.* ) ]] && continue
	dir="$out/$project"; mkdir -p "$dir/app" "$dir/host"; cp "$here/$project/Main.kt" "$dir/app/"
	reference=''; [[ $project == flow ]] && reference='<ItemGroup><PackageReference Include="DotKtX.Coroutines" Version="[0.9.19]" /></ItemGroup>'
	echo "<Project Sdk=\"DotKt.Sdk/$sdk\"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework></PropertyGroup>$reference</Project>" > "$dir/app/app.ktproj"
	echo "== $project"
	dotnet build "$dir/app/app.ktproj" -c Release -v m -o "$dir/bin" > "$dir/build.log" 2>&1 || { echo "BUILD FAILED: $(grep -E 'error|bir2cir:|ilemit:' "$dir/build.log" | head -2 | cut -c1-300)"; failed=1; continue; }
	echo 'MainKt.main(args);' > "$dir/host/Program.cs"
	cases="$(sed -nE 's/^    "([^"]+)" -> .*/\1/p' "$here/$project/Main.kt")"
	for c in $cases; do one jit $c dotnet "$dir/bin/app.dll"; done
	host "$dir/host" "<Reference Include=\"$dir/bin/*.dll\" />" && for c in $cases; do one aot $c "$dir/host/out/host"; done
done
exit $failed
