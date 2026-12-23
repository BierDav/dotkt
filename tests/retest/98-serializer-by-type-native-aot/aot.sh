#!/usr/bin/env bash
# The same program under NativeAOT:  aot.sh [sdk] [rid]   (DOTKT_LOCAL_FEED as for run.sh, default 0.9.41 and linux-x64)
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"; name="$(basename "$here")"; sdk="${1:-0.9.41}"
export RETEST_OUT="${RETEST_OUT:-$here/../../../build/retest}"
"$here/../run.sh" "$name" "$sdk"; out="$RETEST_OUT/$("$here/../run.sh" --label "$sdk")/$name"; out="$(cd "$out" && pwd)"
[[ -f "$out/bin/app.dll" ]] || exit 1
mkdir -p "$out/host"; cp "$out/src/nuget.config" "$out/host/"; cd "$out/host"; echo 'MainKt.main();' > Program.cs
cat > host.csproj <<XML
<Project Sdk="Microsoft.NET.Sdk">
  <PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework><PublishAot>true</PublishAot><InvariantGlobalization>true</InvariantGlobalization></PropertyGroup>
  <ItemGroup><Reference Include="$out/bin/*.dll" /></ItemGroup>
</Project>
XML
dotnet publish host.csproj -c Release -r "${2:-linux-x64}" -o out > publish.log 2>&1 || { grep error publish.log | head -3; exit 1; }
./out/host
