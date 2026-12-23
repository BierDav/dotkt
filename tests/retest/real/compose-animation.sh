#!/usr/bin/env bash
# Bug 2 on the real code: build Compose AnimationCore from BierDav/dotktx.compose and run its animation smoke test.
#   compose-animation.sh <sdk-version> <work-dir>
set -euo pipefail
# The port branches move; the check needs the state that still contains the unmodified upstream code.
pin() { mkdir -p "$2" && git -C "$2" init -q && git -C "$2" fetch -q --depth 1 "https://github.com/BierDav/$1" "$3" && git -C "$2" checkout -q FETCH_HEAD; }
sdk="$1"; work="$2"
case "$sdk" in 0.9.37) co=0.9.16; af=0.9.17 ;; 0.9.42-beta1) co=0.9.20-beta1; af=0.9.22-beta1 ;; *) co=0.9.19; af=0.9.21 ;; esac
[[ -d "$work/.git" ]] || pin dotktx.compose "$work" 5dc98b9b79a8044f192ee2684e14eb2489ed2965
cd "$work"
sed -i.bak -E "s/(\"DotKt\.Sdk(\.Mpp)?\": )\"[^\"]*\"/\1\"$sdk\"/" global.json
sed -i.bak -E -e "s|(<DotKtXAtomicFUVersion>)[^<]*|\1[$af]|" -e "s|(<DotKtXCoroutinesVersion>)[^<]*|\1[$co]|" Directory.Build.props
mkdir -p local-feed   # named in NuGet.config, normally filled by other jobs
export MSBUILDDISABLENODEREUSE=1
dotnet build tests/ui-base-smoke/animation/animation-smoke.ktproj -c Release -v m 2>&1 | tee build.log | grep -E ' error |bir2cir: |ilemit: ' | grep -vE 'collapse|lowered' | sort -u | cut -c1-600 | head -30 || true
dll="$(find artifacts/bin -name animation-smoke.dll -path '*net10.0*' | grep -v ref | head -1)"
[[ -n "$dll" ]] || { echo "BUILD FAILED"; exit 1; }
dotnet "$dll" 2>&1 | tee run.log
