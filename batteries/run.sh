#!/usr/bin/env bash
# run.sh <program> <feed directory> <name>: builds and runs one program with the packages in the feed, output in <name>.txt
set -uo pipefail
root=$(cd "$(dirname "$0")" && pwd); feed=$(cd "$2" && pwd); out=$root/work/$1-$3; mkdir -p "$out"; cp -R "$root/$1/." "$out/"
version=$(ls "$feed" | sed -nE 's/^DotKt\.Toolchain\.(.*)\.nupkg$/\1/p')
echo "{ \"msbuild-sdks\": { \"DotKt.Sdk\": \"$version\" } }" > "$out/global.json"
echo "<configuration><packageSources><clear /><add key=\"local\" value=\"$feed\" /><add key=\"nuget.org\" value=\"https://api.nuget.org/v3/index.json\" /></packageSources></configuration>" > "$out/nuget.config"
export NUGET_PACKAGES=$out/packages
echo "$1 $3: $version from $(cat "$feed/source-commit.txt")"
cd "$out/app" && dotnet build -c Release -v m -o "$out/bin" > "$out/build.log" 2>&1 || { echo "$1 $3: BUILD FAILED"; grep -E 'error|bir2cir:|ilemit:' "$out/build.log" | grep -v lowered | sort -u | head -8 | cut -c1-300; exit 1; }
timeout 300 dotnet "$out/bin/app.dll" > "$out/$3.txt" 2>&1; echo "$1 $3: exit $?, $(wc -l < "$out/$3.txt") lines"
