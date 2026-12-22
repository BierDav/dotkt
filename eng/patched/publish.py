#!/usr/bin/env python3
"""Upload packages to the release; an existing package is never replaced."""
import hashlib, json, os, pathlib, subprocess, sys

REPO = os.environ.get("GITHUB_REPOSITORY", "BierDav/dotkt")
TAG = "ci-clr-patched-sdk"


def gh(*args, check=True):
    return subprocess.run(["gh", *args], check=check, capture_output=True, text=True)


packages = sorted(pathlib.Path(sys.argv[1]).glob("*-bierdav.*.nupkg"))
if not packages:
    sys.exit("no packages with a version of ours")
if gh("release", "view", TAG, "-R", REPO, check=False).returncode:
    gh("release", "create", TAG, "-R", REPO, "--prerelease", "--target", os.environ["GITHUB_SHA"],
       "--title", "Temporary patched DotKt packages",
       "--notes", "DotKt with fixes that are not released upstream yet, and the DotKtX libraries rebuilt "
       "with it. Unofficial and temporary. Guide: eng/patched/README.md at the tag of each build, patched-<version>.")
assets = json.loads(gh("release", "view", TAG, "-R", REPO, "--json", "assets").stdout)["assets"]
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
