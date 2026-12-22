#!/usr/bin/env bash
# Collection operations under NativeAOT, compared with the same assembly on ordinary .NET.
#   run.sh build <sdk|package directory> <work>                compile the Kotlin program and run it on the JIT; <work> must be new
#   run.sh all <work> <rid> <none|stdlib|aotroots|both>        one program with every operation
#   run.sh alone <work> <rid> <roots> [shard] [shards]         one program per basic operation; ONLY="1 5 9" picks numbers
# roots: stdlib = TrimmerRootAssembly DotKt.Stdlib, aotroots = the rd.xml that AotRoots/ writes.
# Needs the .NET SDKs 10 and 11 (.NET 11 for ilc), Java 21 and python3. ILC sets the ILCompiler version (default 11.0.1).
# Exit 1 when results differ, 2 when something could not be built.
set -uo pipefail
here="$(cd "$(dirname "$0")" && pwd)"; mode="$1"; ilc="${ILC:-11.0.1}"
export MSBUILDDISABLENODEREUSE=1 DOTNET_NOLOGO=1 DOTNET_CLI_TELEMETRY_OPTOUT=1
limit() { perl -e 'alarm shift; exec @ARGV' "$@"; }

if [[ "$mode" == build ]]; then
	sdk="$2"; url=https://dotkt.utatane.dev/nuget/index.json; mkdir -p "$3"; work="$(cd "$3" && pwd)"
	[[ -e "$work/app" ]] && { echo "$work is not new"; exit 2; }
	if [[ -d "$sdk" ]]; then url="$(cd "$sdk" && pwd)"; sdk="$(ls "$url" | sed -nE 's/^DotKt\.Toolchain\.(.*)\.nupkg$/\1/p')"; export NUGET_PACKAGES="$work/packages"; fi
	python3 "$here/gen.py" "$work/app" || exit 2
	cat > "$work/app/nuget.config" <<XML
<configuration>
  <packageSources><clear /><add key="dotkt" value="$url" /><add key="nuget.org" value="https://api.nuget.org/v3/index.json" /></packageSources>
  <packageSourceMapping><clear /><packageSource key="dotkt"><package pattern="DotKt.*" /></packageSource><packageSource key="nuget.org"><package pattern="*" /></packageSource></packageSourceMapping>
</configuration>
XML
	mkdir -p "$work/sets"
	echo 'namespace Sets; public class CsSet<T> : System.Collections.Generic.HashSet<T> { }' > "$work/sets/CsSet.cs"
	echo '<Project Sdk="Microsoft.NET.Sdk"><PropertyGroup><TargetFramework>net10.0</TargetFramework></PropertyGroup></Project>' > "$work/sets/sets.csproj"
	echo "<Project Sdk=\"DotKt.Sdk/$sdk\"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework></PropertyGroup><ItemGroup><ProjectReference Include=\"../sets/sets.csproj\" /></ItemGroup></Project>" > "$work/app/app.ktproj"
	(cd "$work/app" && dotnet build -c Release -v m -o "$work/bin") > "$work/build.log" 2>&1 || { grep -E 'error|bir2cir:|ilemit:' "$work/build.log" | grep -v lowered | sort -u | head -5 | cut -c1-400; exit 2; }
	mkdir -p "$work/jit"
	cat > "$work/jit/Program.cs" <<'CS'
foreach (var line in File.ReadLines(args[0])) { var n = line.Split('\t')[0]; Console.WriteLine($"#{n}"); typeof(AloneKt).GetMethod("alone_" + n)!.Invoke(null, null); }
CS
	cat > "$work/jit/jit.csproj" <<XML
<Project Sdk="Microsoft.NET.Sdk"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework><ImplicitUsings>enable</ImplicitUsings></PropertyGroup>
<ItemGroup><Reference Include="$work/bin/*.dll" /></ItemGroup></Project>
XML
	(cd "$work/jit" && dotnet build -c Release -v m -o "$work/jit/out") > "$work/jit.log" 2>&1 || { grep error "$work/jit.log" | head -3; exit 2; }
	limit 600 dotnet "$work/bin/app.dll" > "$work/jit-all.txt" 2>&1; tail -1 "$work/jit-all.txt" | grep -q '^END' || { echo 'the JIT run did not finish'; tail -3 "$work/jit-all.txt"; exit 2; }
	limit 600 dotnet "$work/jit/out/jit.dll" "$work/app/alone.txt" > "$work/jit-alone.txt" 2>&1 || { tail -3 "$work/jit-alone.txt"; exit 2; }
	echo "$(wc -l < "$work/jit-all.txt") results on the JIT"; exit 0
fi

work="$(cd "$2" && pwd)"; rid="$3"; roots="$4"; items=''
if [[ $roots == aotroots || $roots == both ]]; then
	if [[ ! -f "$work/roots.rd.xml" ]]; then
		(cd "$here/AotRoots" && dotnet build -c Release -o "$work/aotroots") > "$work/aotroots.log" 2>&1 || { grep error "$work/aotroots.log" | head -3; exit 2; }
		DOTNET_ROLL_FORWARD=LatestMajor dotnet "$work/aotroots/AotRoots.dll" "$work/bin" "$work/roots.rd.xml" app > "$work/roots.txt" || exit 2
	fi
	items+="<RdXmlFile Include=\"$work/roots.rd.xml\" />"
fi
[[ $roots == stdlib || $roots == both ]] && items+='<TrimmerRootAssembly Include="DotKt.Stdlib" />'
echo '{ "sdk": { "version": "11.0.100", "rollForward": "latestFeature" } }' > "$work/global.json"; cd "$work"
project() { # <directory>
	mkdir -p "$1"
	cat > "$1/host.csproj" <<XML
<Project Sdk="Microsoft.NET.Sdk">
  <PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net11.0</TargetFramework><PublishAot>true</PublishAot><RuntimeFrameworkVersion>$ilc</RuntimeFrameworkVersion><InvariantGlobalization>true</InvariantGlobalization></PropertyGroup>
  <ItemGroup><Reference Include="$work/bin/*.dll" />$items<KnownILCompilerPack Update="Microsoft.DotNet.ILCompiler" ILCompilerPackVersion="$ilc" /></ItemGroup>
</Project>
XML
}
publish() { # <directory>
	dotnet publish "$1/host.csproj" -c Release -r "$rid" -o "$1/out" > "$1/publish.log" 2>&1 && [[ -x "$1/out/host" ]] && return
	echo "PUBLISH FAILED: $(grep -E 'error' "$1/publish.log" | head -2 | cut -c1-300)"; return 2
}

if [[ "$mode" == all ]]; then
	dir="$work/all-$roots-$rid"; project "$dir"; echo 'MainKt.main(args);' > "$dir/Program.cs"; publish "$dir" || exit 2
	grep -oE "$rid\.Microsoft\.DotNet\.ILCompiler/[0-9.]*" "$dir/obj/project.assets.json" | sort -u
	result="$work/aot-all-$roots-$rid.txt"; : > "$result"; start=0
	while :; do # continue behind an operation that ends the process
		limit 600 "$dir/out/host" $start > "$dir/part.txt" 2>"$dir/part.err"; rc=$?
		cat "$dir/part.txt" >> "$result"
		tail -1 "$dir/part.txt" | grep -q '^END' && break
		last="$(grep -oE '^[0-9]+ ' "$dir/part.txt" | tail -1)"; [[ -n "$last" ]] || { echo "the program did not start (rc $rc)"; head -3 "$dir/part.err"; exit 2; }
		printf '\nCRASH rc=%s %s\n' $rc "$(grep -v '^ *at ' "$dir/part.err" | head -2 | tr '\n' ' ' | cut -c1-200)" >> "$result"; start=$((last + 1))
	done
	python3 -I "$here/compare.py" all "$work/jit-all.txt" "$result"; exit
fi

shard="${5:-0}"; shards="${6:-1}"; jobs="${JOBS:-3}"; result="$work/aot-alone-$roots-$rid-$shard.txt"
worker() { # <number>: every <jobs>th program of this shard, in one project directory
	local dir="$work/alone-$roots-$shard-$1" i=0 n rc; project "$dir"
	for n in ${ONLY:-$(cut -f1 "$work/app/alone.txt" | awk -v s="$shard" -v m="$shards" '(NR - 1) % m == s')}; do
		(( i++ % jobs == $1 )) || continue
		echo "AloneKt.alone_$n();" > "$dir/Program.cs"; echo "#$n"
		publish "$dir" || continue
		limit 60 "$dir/out/host" 2>"$dir/err"; rc=$?; (( rc == 0 )) || echo "CRASH rc=$rc $(head -2 "$dir/err" | tr '\n' ' ' | cut -c1-200)"
	done
}
for ((w = 0; w < jobs; w++)); do worker $w > "$result.$w" & done; wait
for ((w = 0; w < jobs; w++)); do cat "$result.$w"; done > "$result"
python3 -I "$here/compare.py" alone "$work/jit-alone.txt" "$result" "$work/app/alone.txt"
