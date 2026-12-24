# Trial packages of upstream main

DotKt 0.9.42-main.e74684daa.1 is upstream main at e74684daa, unchanged except for this version number. It is for running our bug
programs before upstream's release. There are no DotKtX libraries for it. **Don't use it in an application.**

This branch adds one commit to upstream main: the version, this folder and the job `trial_publish_sdk` in `verify.yml`. The packages are
assets of the release [`trial-e74684daa`](https://github.com/BierDav/dotkt/releases/tag/trial-e74684daa). `verify` runs upstream's full gate on this branch.
