# Kishoreganj Telescope 24 Android App

Simple Kotlin WebView app loading the news portal:
https://muse.ai/s/kishoreganj-telescope-24-uxh6x0gtx0rdxdxg/axFcCx19Mo63WD6Yw5RaE4tRsuZjAbjGJYhhKE3bSK0

Features: splash screen, app icon from final logo, pull-to-refresh, back navigation, offline message + retry, external links open in browser, shareNews() helper.

## Build APK (Android Studio)
1. Open this folder in Android Studio.
2. Let Gradle sync finish.
3. Build > Build APK(s), or Run on phone.
4. Debug APK: app/build/outputs/apk/debug/app-debug.apk

## Build APK (GitHub)
1. Push this folder to a GitHub repo.
2. GitHub > Actions > Build APK > Run workflow.
3. Download artifact `app-debug` (app-debug.apk), install on phone (allow unknown apps).

Note: APK was NOT built in Muse workspace (no Android SDK there); source + workflow are ready.
