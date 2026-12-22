#!/usr/bin/env bash
# Build and run every program in tests/retest/issues exactly as it is and print its output.
#   issues.sh <sdk-version|main> [feed]      `main` uses the DotKt.* packages in feed
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"; sdk="$1"; feed="${2:-}"; url=https://dotkt.utatane.dev/nuget/index.json
out="$here/../../build/issues/$sdk"; rm -rf "$out"; mkdir -p "$out"; out="$(cd "$out" && pwd)"
if [[ "$sdk" == main ]]; then
	sdk="$(ls "$feed" | sed -nE 's/^DotKt\.Toolchain\.(.*)\.nupkg$/\1/p')"; url="$feed"
	export NUGET_PACKAGES="$out/packages"   # the packed SDK reuses a released version number
fi
export MSBUILDDISABLENODEREUSE=1 DOTNET_NOLOGO=1 DOTNET_CLI_TELEMETRY_OPTOUT=1
one() {
	local dir="$out/$1"; mkdir -p "$dir"; cp "$here/issues/$1/Main.kt" "$dir/"; cd "$dir" || return
	cat > app.ktproj <<XML
<Project Sdk="DotKt.Sdk/$sdk">
  <PropertyGroup>
    <OutputType>Exe</OutputType>
    <TargetFramework>net10.0</TargetFramework>
  </PropertyGroup>
</Project>
XML
	cat > nuget.config <<XML
<configuration>
  <packageSources><clear /><add key="dotkt" value="$url" /><add key="nuget.org" value="https://api.nuget.org/v3/index.json" /></packageSources>
  <packageSourceMapping><clear />
    <packageSource key="dotkt"><package pattern="DotKt.*" /></packageSource>
    <packageSource key="nuget.org"><package pattern="*" /></packageSource>
  </packageSourceMapping>
</configuration>
XML
	if dotnet build -c Release -v m -o bin > build.log 2>&1; then dotnet bin/app.dll > out.txt 2>&1
	else echo 'BUILD FAILED' > out.txt; grep -E 'bir2cir: |ilemit: |error' build.log | grep -vE 'lowered|collapse|MSB3073| Error' | sort -u >> out.txt; fi
}
names=($(ls "$here/issues"))
one "${names[0]}"   # fills the package cache
for name in "${names[@]:1}"; do
	while (( $(jobs -rp | wc -l) >= 3 )); do sleep 0.2; done
	one "$name" &
done
wait
for name in "${names[@]}"; do echo "== $name"; head -8 "$out/$name/out.txt" | cut -c1-600; done
