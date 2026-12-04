# Android external-entry regression fixture

Run `bash experiments/frontend-check/build.sh` with a JDK, ANDROID_HOME and Build Tools 34.0.0. The resulting fixture APK is in a new ignored .local directory. To reproduce manually, build Sender.java and Games.java with the Android 34 SDK and this folder's manifest as a separate test APK. Bundle three assets called game.p8, game.p8.png and bad. Use the original docs/release/beta2/native-blank-plate.p8 and experiments/android-host/tests/fixtures/lights-0.2.7.p8.png for the games, and plain text for bad. Install the fixture only in a test environment. Its content provider serves these three fixtures read-only.

Open the synthetic caller on the selected **emulator** using:

```sh
adb -e shell am start -f 0x18000000 -n art.pikonest.frontendcheck/.Sender
adb -e shell 'am start -f 0x18000000 -n art.pikonest.frontendcheck/.Sender --ez send true --es name "Луна 1.p8.png"'
```

Without a prepared runtime both requests should open Runtime setup. Back should reveal Sender. Repeat with `--es name bad.p8`, `--es name logo.png` and `--ez deny true`. Each should show the entry error screen and allow Back. The flag starts a fresh synthetic caller task. Use an empty test install for setup continuation and a retained installation for repeat-play/save tests.

Compile android-tests/FrontendIntentTest.java against android.jar and the product classes. Dex the test separately, push it and the product host dex into a test-only directory on an emulator, then run `CLASSPATH=TEST.dex:HOST.dex app_process / art.pikoos.runtimelab.FrontendIntentTest` in its shell. This checks VIEW, MAIN, SEND, URI versus rom precedence, Unicode, encoded paths and malformed actions using Android's real Intent implementation. The portable PendingFrontendGameTest covers snapshot consumption, replacement, cancel, replay and truncation.
