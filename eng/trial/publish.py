#!/usr/bin/env python3
"""Upload packages to the release; an existing package is never replaced."""
import hashlib, json, os, pathlib, subprocess, sys

REPO = os.environ.get("GITHUB_REPOSITORY", "BierDav/dotkt")
TAG = "trial-4b9d5b8e0"


def gh(*args):
    result = subprocess.run(["gh", *args], capture_output=True, text=True)
    if result.returncode:
        sys.exit(f"gh {' '.join(args[:3])} failed: {result.stderr}")
    return result.stdout


packages = sorted(pathlib.Path(sys.argv[1]).glob("*-main.4b9d5b8e0.*.nupkg"))
if not packages:
    sys.exit("no packages with a version of ours")
# The release exists already: the token of a workflow may not tag a commit that changes workflow files.
assets = json.loads(gh("release", "view", TAG, "-R", REPO, "--json", "assets"))["assets"]
published = {asset["name"]: asset.get("digest") for asset in assets}
for package in packages:
    digest = "sha256:" + hashlib.sha256(package.read_bytes()).hexdigest()
    if package.name not in published:
        gh("release", "upload", TAG, str(package), "-R", REPO)
        print("published", package.name)
    elif published[package.name] == digest:
        print("already published", package.name)
    else:
        sys.exit(f"{package.name} is published with other content; use a new build number")
