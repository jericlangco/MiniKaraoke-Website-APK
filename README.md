# Mini Karaoke Website

Android Studio project for a separate Android app that opens the existing Mini Karaoke website.

- App name: Mini Karaoke Website
- Package ID: `com.jericlangco.minikaraokewebsite`
- Website: `https://jericlangco.github.io/Minikaraoke-Website/`
- Minimum Android version: Android 6.0 (API 23)
- Target SDK: 35

This is a WebView wrapper. It does not modify or replace the original Mini Karaoke karaoke-player APK.

## Build with GitHub Actions
1. Create a new GitHub repository for this project.
2. Upload the contents of this ZIP to the repository root.
3. Open **Actions** and run **Build Mini Karaoke Website APK**, or push to `main`.
4. Download the `Mini-Karaoke-Website-debug-APK` artifact from the completed workflow run.
5. Inside the downloaded artifact, install `app-debug.apk` on your Android device.

The workflow builds a debug APK for testing. For public distribution, create a signed release build with your own private signing key. Never commit signing keys or passwords.

## Change the website address
If your published website URL is different, edit `WEBSITE_URL` in:
`app/src/main/java/com/jericlangco/minikaraokewebsite/MainActivity.java`
