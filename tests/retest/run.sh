#!/usr/bin/env bash
# Build and run one repro against one DotKt SDK, and write a one-line verdict.
#   tests/retest/run.sh <repro> [sdk-version]      (default 0.9.41)
# Environment: DOTKTX_COROUTINES_VERSION, RETEST_OUT, RETEST_PACKAGES, DOTKT_LOCAL_FEED: a directory with DotKt.* packages. When it has DotKtX.*
# packages too, they replace the published ones.
# Exit 0: every check passed (the bug is gone). Exit 1: BROKEN (build error or failed check), or BLOCKED (a published
# DotKtX package is not readable by this SDK, so the repro never got to its own code).
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
repro="${1:?usage: run.sh <repro> [sdk-version]}"
sdk="${2:-0.9.41}"
label="$sdk"
# Feeds with the same version number must not share a package cache, so the label contains a hash of the packages.
if [[ -n "${DOTKT_LOCAL_FEED:-}" ]]; then
	hash="$({ sha256sum "$DOTKT_LOCAL_FEED"/DotKt.*.nupkg 2>/dev/null || shasum -a 256 "$DOTKT_LOCAL_FEED"/DotKt.*.nupkg; } | cut -c1-64 | sort | { sha256sum 2>/dev/null || shasum -a 256; } | cut -c1-8)"
	label="$sdk-local-$hash"
fi
[[ "$repro" != --label ]] || { echo "$label"; exit 0; }
case "$sdk" in 0.9.37) coroutines_default=0.9.16 ;; 0.9.42-beta*) coroutines_default=0.9.20-beta1 ;; *) coroutines_default=0.9.19 ;; esac
coroutines="${DOTKTX_COROUTINES_VERSION:-$coroutines_default}"
out="${RETEST_OUT:-$here/../../build/retest}/$label/$repro"
rm -rf "$out"; mkdir -p "$out/src"; out="$(cd "$out" && pwd)"
cp -R "$here/$repro/." "$out/src/"; cp "$here/Directory.Build.props" "$out/src/"
[[ -d "$out/src/app" ]] && cp "$here/_shared/Check.kt" "$out/src/app/"

versions=(); local_source=''; local_map=''; dotkt_pattern='<package pattern="DotKt.*" />'
if [[ -n "${DOTKT_LOCAL_FEED:-}" ]]; then
	# The packed SDK reuses a released version number: keep it out of every shared package cache, also out of one that the caller names.
	export NUGET_PACKAGES="${RETEST_PACKAGES:-$out/../packages}"
	local_source="<add key=\"local\" value=\"$DOTKT_LOCAL_FEED\" />"
	dotkt_pattern=''; local_map='<package pattern="DotKt.*" />'
	# An exact name wins over the pattern DotKtX.*, so a package that the feed does not have still comes from the published feed.
	while read -r id version; do
		local_map+="<package pattern=\"$id\" />"
		case "$id" in
			DotKtX.Coroutines) coroutines="$version" ;;
			DotKtX.AndroidX.Compose.Runtime) versions+=("-p:DotKtXComposeVersion=$version") ;;
			DotKtX.Serialization.Core) versions+=("-p:DotKtXSerializationVersion=$version") ;;
		esac
	done < <(ls "$DOTKT_LOCAL_FEED" | sed -nE 's/^(DotKtX\.[A-Za-z.]+)\.([0-9]+\.[0-9]+\.[0-9]+.*)\.nupkg$/\1 \2/p')
	local_map="<packageSource key=\"local\">$local_map</packageSource>"
fi
cat > "$out/src/nuget.config" <<XML
<configuration>
  <packageSources><clear />$local_source
    <add key="dotkt" value="https://dotkt.utatane.dev/nuget/index.json" />
    <add key="nuget.org" value="https://api.nuget.org/v3/index.json" />
  </packageSources>
  <packageSourceMapping><clear />$local_map
    <packageSource key="dotkt">$dotkt_pattern<package pattern="DotKtX.*" /></packageSource>
    <packageSource key="nuget.org"><package pattern="*" /></packageSource>
  </packageSourceMapping>
</configuration>
XML
cat > "$out/src/global.json" <<JSON
{ "msbuild-sdks": { "DotKt.Sdk": "$sdk", "DotKt.Sdk.Mpp": "$sdk" } }
JSON

export MSBUILDDISABLENODEREUSE=1 DOTNET_CLI_TELEMETRY_OPTOUT=1 DOTNET_NOLOGO=1
cd "$out/src/app"
if ! dotnet build -c Release -v m -o "$out/bin" "-p:DotKtXCoroutinesVersion=$coroutines" ${versions[@]+"${versions[@]}"} > "$out/build.log" 2>&1; then
	phase=build
	detail="$(grep -E 'error|bir2cir:|ilemit:|Unhandled|Exception' "$out/build.log" | grep -vE '^ *[0-9]+ Error|MSB3073.*exited|warning|ref-reader collapse|bir2cir: lowered' | sort -u | head -4 | sed -E "s|$out/src/||g; s/ \[[^]]*ktproj\]$//")"
	[[ -n "$detail" ]] || detail="$(tail -5 "$out/build.log")"
	status=BROKEN
	# A published DotKtX package this SDK cannot read says nothing about the bug.
	if grep -qE 'dll2klib: (trusted|unexpected carrier)' "$out/build.log"; then status=BLOCKED; detail="$(grep -hE 'dll2klib: (trusted|unexpected carrier)' "$out/build.log" | sort -u | head -1)"; fi
else
	phase=run
	perl -e 'alarm shift; exec @ARGV' 60 dotnet "$out/bin/app.dll" > "$out/run.log" 2>&1; code=$?
	if [[ $code == 0 ]] && grep -q '^ALL PASS' "$out/run.log"; then status=FIXED; detail="$(grep -c ^PASS "$out/run.log") checks pass"
	else status=BROKEN; detail="exit $code; $(grep -E '^FAIL|Unhandled|Exception' "$out/run.log" | head -4)"; fi
fi
printf '%s\t%s\t%s\t%s\t%s\n' "$repro" "$label" "$status" "$phase" "$(printf %s "$detail" | tr '\t\n' '  ' | cut -c1-900)" | tee "$out/result.tsv"
[[ $status == FIXED ]]
