# NovaHome Android Launcher

A starter native Android launcher project.

## Features
- Home screen with clock/date and search field
- App drawer populated from launchable apps installed on the device
- App search
- Favorites shortcuts for Phone, Messages, Camera, and Settings
- Accent-color settings
- Android HOME intent so it can be selected as a default launcher

## Build in a browser with GitHub Actions
1. Create a GitHub repository and upload the contents of this folder (including `.github/workflows/build.yml`).
2. Open the repository's **Actions** tab and enable Actions if prompted.
3. Choose **Build NovaHome APK** and press **Run workflow** (or push a commit to `main`).
4. When the run succeeds, open it and download the `NovaHome-debug-apk` artifact.
5. Extract the downloaded ZIP to find `app-debug.apk`.
6. Transfer the APK to your Android device and install it. Android may ask you to allow installation from the browser/files app you used.
7. Open Android Settings → Apps → Default apps → Home app (wording varies by device) and choose NovaHome.

The workflow uses GitHub Actions to build the APK in the cloud and uploads the APK as a workflow artifact. Artifacts are temporary (configured for 14 days).

## Important notes
- This is a first prototype, not a production launcher.
- The APK is a debug build. For public distribution, create a release build and securely manage a signing key.
- Android version and device manufacturers may restrict visibility of some installed apps. Test on the target device.
