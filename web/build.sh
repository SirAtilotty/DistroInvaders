#!/usr/bin/env bash
# Oyunu tarayıcı sürümüne derler. web/dist/ siteye konacak her şeyi içerir.
# Gerekenler: Java 17+, Maven, Python 3. Maven başka yerdeyse: MVN=/yol/mvn ./build.sh
set -euo pipefail
cd "$(dirname "$0")"
python3 prepare.py ../DistroInvaders.java src/main/java/DistroInvaders.java
"${MVN:-mvn}" -q -B package
rm -rf dist && mkdir dist
cp target/web/game.js site/* ../assets/*.png dist/
echo "hazır: web/dist"
