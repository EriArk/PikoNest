#!/usr/bin/env bash
set -eu
repo=$(cd "$(dirname "$0")/../.." && pwd)
mkdir -p "$repo/.local"
cd "$(mktemp -d "$repo/.local/frontend-check.XXXXXX")"
platform=$ANDROID_HOME/platforms/android-34/android.jar
bt=$ANDROID_HOME/build-tools/34.0.0
mkdir -p assets classes dex
cp "$repo/docs/release/beta2/native-blank-plate.p8" assets/game.p8
cp "$repo/experiments/android-host/tests/fixtures/lights-0.2.7.p8.png" assets/game.p8.png
echo malformed > assets/bad
javac --release 8 -cp "$platform" -d classes "$repo"/experiments/frontend-check/{Sender,Games}.java
jar cf fixture.jar -C classes .
"$bt"/d8 --min-api 26 --lib "$platform" --output dex fixture.jar
"$bt"/aapt package -f -M "$repo/experiments/frontend-check/AndroidManifest.xml" -A assets -I "$platform" -F unsigned.apk
(cd dex && "$bt"/aapt add ../unsigned.apk classes.dex)
"$bt"/zipalign -f 4 unsigned.apk aligned.apk
keytool -genkeypair -alias test -dname CN=Fixture -keyalg RSA -keystore test.jks -storepass android -keypass android -validity 30
"$bt"/apksigner sign --ks test.jks --ks-pass pass:android --out caller.apk aligned.apk
printf 'Test caller: %s/caller.apk\n' "$PWD"
