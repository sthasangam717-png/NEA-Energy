# Nea Energy — Native Android build source

This is the native Android wrapper project for the Nea Energy app. It packages the latest web interface inside an Android WebView and uses AndroidX BiometricPrompt to protect Admin Mode with the device's enrolled strong biometric (fingerprint on supported Pixel devices). If biometric authentication is unavailable or cancelled, the app falls back to the Admin PIN configured in the app's Settings.

## Build APK in GitHub Actions (phone-friendly)
1. Upload the contents of this folder into the root of your existing `NEA-Energy` GitHub repository. Keep the existing GitHub Pages files at repository root; this project adds `app/`, Gradle files and `.github/workflows/` alongside them.
2. Commit the upload.
3. Open the repository's **Actions** tab and select **Build Nea Energy APK**.
4. Wait for the workflow to finish successfully.
5. Open the completed workflow run, find **Artifacts**, and download `Nea-Energy-Android-APK`.
6. Extract the downloaded artifact ZIP on Android and install `app-debug.apk`. Android may ask you to allow Chrome/GitHub to install unknown apps.

## Included behaviour
- Native Android launcher app named Nea Energy.
- App loads the bundled local HTML, so the app does not depend on GitHub Pages to run.
- Admin Mode requests native biometric authentication; successful biometric verification opens Admin Mode. If biometric is not enrolled, unavailable, or cancelled, Admin PIN is requested as fallback.
- Accountant Mode remains PIN-protected and read-only in the interface.
- App data is stored locally in WebView local storage on this phone. Export a backup from Settings before uninstalling or clearing app data.

## Important limitations before real-world use
- This is a debug APK workflow, not a Play Store release/signing setup.
- The current app's PINs and local records are prototype-grade. Anyone with sufficient device/debug access or modified app files may bypass client-side controls. Keep the phone secured and export backups.
- The app is a manual charging/wallet record tool; it does not communicate with physical EV chargers or payment systems.
- The project requires a successful GitHub Actions build before an APK exists. No compiled APK is included in this source ZIP.
