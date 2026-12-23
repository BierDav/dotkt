#!/usr/bin/env bash
# Run the whole table against one or more SDKs and print one column for each.
#   tests/retest/all.sh <sdk>...        e.g.  all.sh 0.9.41 build:5        (--feed <sdk> only downloads its packages)
# <sdk> is a released version, a directory with DotKt.*.nupkg (and DotKtX.*.nupkg) files, run:<id>, the `ci-nuget-feed` of a
# verify run, build:<n>, the patched packages <version>-bierdav.<n>, or trial:<commit>, upstream main packed at that commit; all from $FEED_REPO
# (default BierDav/dotkt; needs gh).
# JOBS sets how many repros run at once (default 3), ONLY is a regex on their names.
# Exit 1 when a repro has more failures with a later SDK than with the first one, 2 when an SDK or a result is missing.
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"; build="$here/../../build"; mkdir -p "$build"; build="$(cd "$build" && pwd)"
[[ $# -gt 0 ]] || { sed -n '2,10p' "$0"; exit 2; }
fetch() { # <sdk>: prints the directory with its packages, nothing for a released version
	local repo="${FEED_REPO:-BierDav/dotkt}" feed=''
	case "$1" in
		run:*) feed="$build/feeds/${1#run:}"; [[ -d "$feed" ]] || gh run download "${1#run:}" -R "$repo" -n ci-nuget-feed -D "$feed" >&2 || return 1 ;;
		build:*) feed="$build/feeds/build${1#build:}"
			[[ -d "$feed" ]] || gh release download ci-clr-patched-sdk -R "$repo" -p "*-bierdav.${1#build:}.nupkg" -D "$feed" >&2 || return 1 ;;
		trial:*) feed="$build/feeds/trial-${1#trial:}"
			[[ -d "$feed" ]] || gh release download "trial-${1#trial:}" -R "$repo" -p '*.nupkg' -D "$feed" >&2 || return 1 ;;
		*) [[ ! -d "$1" ]] || feed="$(cd "$1" && pwd)" ;;
	esac
	echo "$feed"
}
[[ "$1" != --feed ]] || { fetch "$2"; exit; }
export RETEST_OUT="$build/retest-all/$(date +%Y%m%d-%H%M%S)-$$"; mkdir -p "$RETEST_OUT"
names="$(ls "$here" | grep -E '^[0-9]' | grep -E "${ONLY:-.}")"
labels=()
for spec in "$@"; do
	version="$spec"
	feed="$(fetch "$spec")" || exit 2
	if [[ -n "$feed" ]]; then
		version="$(ls "$feed" | sed -nE 's/^DotKt\.Toolchain\.(.*)\.nupkg$/\1/p')"
		[[ -n "$version" ]] || { echo "no DotKt.Toolchain package in $feed" >&2; exit 2; }
		echo "$spec = $version from $(cat "$feed/source-commit.txt" 2>/dev/null || echo 'an unknown commit')"
	fi
	label="$(DOTKT_LOCAL_FEED="$feed" "$here/run.sh" --label "$version")"; labels+=("$label")
	# The first one alone, so that the package cache is filled once.
	first="$(head -1 <<<"$names")"
	DOTKT_LOCAL_FEED="$feed" "$here/run.sh" "$first" "$version" > /dev/null
	tail -n +2 <<<"$names" | DOTKT_LOCAL_FEED="$feed" xargs -P "${JOBS:-3}" -I{} "$here/run.sh" {} "$version" > /dev/null
done
python3 -I - "$RETEST_OUT" "$names" "${labels[@]}" -- "$@" <<'P'
import sys, os, re
out, names, rest = sys.argv[1], sys.argv[2].split(), sys.argv[3:]
cut = rest.index('--'); labels, specs = rest[:cut], rest[cut+1:]
def result(label, name):
    d = f'{out}/{label}/{name}'
    try: verdict, phase = open(d + '/result.tsv').read().split('\t')[2:4]
    except (OSError, ValueError): return 'NO RESULT', None, None
    if verdict == 'BLOCKED': return verdict, None, None
    if phase == 'build': return 'build error', 1000, {'build'}
    log = open(d + '/run.log', errors='replace').read()
    failed, passed = (re.findall(rf'^{w} (.*?): ', log, re.M) for w in ('FAIL', 'PASS'))
    if verdict == 'FIXED': return 'ok', 0, set()
    if not re.search(r'^FAILED', log, re.M): return f'crash after {len(failed) + len(passed)} checks', 900, set(failed) | {'crash'}
    return f'{len(failed)} of {len(failed) + len(passed)} fail', len(failed), set(failed)
worse = missing = 0
print('| Repro | ' + ' | '.join(specs) + ' | |\n|---|' + '---|' * (len(specs) + 1))
for n in names:
    r = [result(l, n) for l in labels]; missing += any(x[0] == 'NO RESULT' for x in r)
    note = ''
    known = [x for x in r if x[1] is not None]
    if len(known) > 1 and known[0] is r[0]:
        new = set().union(*(x[2] - r[0][2] for x in known[1:])) if r[0][1] < 900 else set()
        if any(x[1] > r[0][1] for x in known[1:]) or new: note = 'WORSE: ' + (', '.join(sorted(new)) or 'more failures'); worse += 1
        elif known[-1][1] == 0 < r[0][1]: note = 'fixed'
        elif known[-1][1] < r[0][1]: note = 'partly fixed'
    print(f'| {n} | ' + ' | '.join(x[0] for x in r) + f' | {note} |')
print(f'\nLogs: {out}')
sys.exit(2 if missing else 1 if worse else 0)
P
