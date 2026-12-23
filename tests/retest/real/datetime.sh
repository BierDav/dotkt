#!/usr/bin/env bash
# Bug 7 on the real code: build kotlinx-datetime from BierDav/kotlinx-datetime and run its smoke test and ILVerify.
#   datetime.sh <sdk-version> <work-dir>       (ILVERIFY = path of the ilverify tool, optional)
set -euo pipefail
# The port branches move; the check needs the state that still contains the unmodified upstream code.
pin() { mkdir -p "$2" && git -C "$2" init -q && git -C "$2" fetch -q --depth 1 "https://github.com/BierDav/$1" "$3" && git -C "$2" checkout -q FETCH_HEAD; }
sdk="$1"; work="$2"
[[ -d "$work/.git" ]] || pin kotlinx-datetime "$work" 94aeb54295266e40f0c2a1d6252377de2dafa210
ser="$work/clr/artifacts/kotlinx.serialization"
[[ -d "$ser/.git" ]] || pin kotlinx.serialization "$ser" 129e73db76a53b10ac0e64ab6fa0aa07bf22927e
sed -i.bak -E "s/(\"DotKt\.Sdk(\.Mpp)?\": )\"[^\"]*\"/\1\"$sdk\"/" "$work/clr/global.json" "$ser/clr/global.json"
# 0.9.41 cannot compile a ComparableTimeMark subclass (repro 14). Take the deprecated asTimeSource() out to get further.
clock="$work/core/common/src/Clock.kt"
if [[ "$sdk" != 0.9.37 && "$sdk" != 0.9.42-* && -z "${KEEP_CLOCK:-}" ]] && grep -q 'class InstantTimeMark' "$clock"; then
	n="$(grep -n '@Deprecated("This function is deprecated because Clock.System.asTimeSource' "$clock" | cut -d: -f1)"
	m="$(awk -v n="$n" 'NR<n && /^\/\*\*/{m=NR} END{print m}' "$clock")"
	e="$(awk -v n="$n" 'NR>n && /^private class InstantTimeMark/{c=1} c && /^}/{print NR; exit}' "$clock")"
	sed -i.bak "${m},${e}d" "$clock"
fi
cd "$work/clr"
export MSBUILDDISABLENODEREUSE=1
dotnet build tests/datetime-smoke/datetime-smoke.ktproj -c Release -v m 2>&1 | tee build.log | grep -E ' error |bir2cir: |ilemit: ' | grep -vE 'collapse|lowered' | sort -u | cut -c1-600 | head -30 || true
dll="$(find artifacts/bin -name datetime-smoke.dll -path '*net10.0*' | grep -v ref | head -1)"
[[ -n "$dll" ]] || { echo "BUILD FAILED"; exit 1; }
dotnet "$dll" 2>&1 | tee run.log | grep -vE '^ok' || true
if [[ -n "${ILVERIFY:-}" ]]; then
	bin="$(dirname "$dll")"; rt="$(dotnet --list-runtimes | awk '/NETCore.App 10/{gsub(/[][]/,"",$3); print $3"/"$2}' | tail -1)"
	"$ILVERIFY" "$bin/DotKtX.Kotlinx.DateTime.dll" -r "$rt/*.dll" -r "$bin/*.dll" 2>&1 | tee ilverify.log | cut -c1-600 | tail -40 || true
fi
grep -q 'SMOKE PASSED' run.log
