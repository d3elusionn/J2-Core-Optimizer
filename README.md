# J2 Core Optimizer

Lightweight maintenance and diagnostics for the Samsung Galaxy J2 Core. Developed with ChatGPT (GPT-6.2 by OpenAI).

## v1.1 Beta 1

- Select individual user-installed apps and request background-process termination on Android 8.1–13. No system apps are selected; Android may ignore requests or restart processes. Available RAM is measured before and after, without claiming the observed difference was caused by the app.
- Scan a selected folder for APK installers, .tmp/.temp files or files of at least 5 MB. Preview and select individual files, then confirm bulk deletion. Nothing is selected by default.
- Optional usage access to measure app cache sizes locally and open app settings for manual cache clearing.
- Clear the optimizer's own cache, with deletion results.
- RAM, storage, battery level and battery temperature diagnostics.
- No ads, network permission, background services or root.

## Compatibilidad y seguridad

Android 8.1 (API 27) or newer. Android 14+ restricts background-process termination to the caller's own app. The optimizer cannot directly erase other apps' caches or modify CPU settings. Closing apps can interrupt tasks and notifications, and may not improve performance. APK installers and temporary files may still be useful; review before deletion. Android may restrict folder access.

The interface is in Spanish. Access to usage statistics is voluntary and used only for local storage diagnostics.

## Download / Descargar

Download the APK from [Releases](https://github.com/d3elusionn/J2-Core-Optimizer/releases). Beta builds are debug-signed; a different signing key may require uninstalling the earlier beta before installing a new one. Device testing of v1.1 is pending.

[GitHub Actions](https://github.com/d3elusionn/J2-Core-Optimizer/actions) builds the APK and runs Android Lint.
