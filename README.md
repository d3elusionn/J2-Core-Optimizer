# J2 Core Optimizer

Lightweight maintenance and diagnostics designed for the Samsung Galaxy J2 Core (SM-J260 series), with Android 8.1 or newer. Developed with ChatGPT (GPT-6.2 by OpenAI).

Herramienta ligera de mantenimiento y diagnóstico diseñada para Samsung Galaxy J2 Core (serie SM-J260), con Android 8.1 o superior.

**[Changelog / Historial de cambios](CHANGELOG.md)** · **[Releases / Descargas](https://github.com/d3elusionn/J2-Core-Optimizer/releases)**

## Supported devices / Dispositivos compatibles

| Device / Dispositivo | OS / Sistema | Validation / Validación |
| --- | --- | --- |
| Samsung Galaxy J2 Core (SM-J260 series) | Android 8.1 Go or newer | Initial v1.0 tested by project user; latest beta pending / v1.0 probada por el usuario del proyecto; última beta pendiente |
| Other Android devices | Android 8.1+ | Potential, not the primary target / Potencial, no son el objetivo principal |

Minimum Android version is 8.1 (API 27). The Galaxy J2 Core is the primary design target; other devices may install the APK but have not been validated. For Galaxy J2 Prime, A02, A11 and broader device support, see [Galaxy Optimizer](https://github.com/d3elusionn/Galaxy-Optimizer).

La versión mínima es Android 8.1 (API 27). El Galaxy J2 Core es el objetivo principal; otros equipos podrían instalar el APK, pero no están validados. Para J2 Prime, A02, A11 y otros modelos, utiliza [Galaxy Optimizer](https://github.com/d3elusionn/Galaxy-Optimizer).

## Additional potentially compatible phones / Otros teléfonos potencialmente compatibles

These are examples of devices that may run the APK if their **installed Android version** meets the requirement. They are not certified or physically tested models. Some older variants shipped with an earlier Android version and require an update. The app is not restricted by manufacturer. 

Estos son ejemplos de equipos que podrían ejecutar el APK si su **versión instalada de Android** cumple el requisito. No son modelos certificados ni probados físicamente. Algunas variantes antiguas necesitan actualizar Android. La aplicación no está restringida por fabricante.

| Example models / Modelos de ejemplo | Requirement / Requisito |
| --- | --- |
| Samsung Galaxy J4, J4 Core, J6, J8 | Android 8.1+ required |
| Samsung Galaxy A01, A01 Core, A02, A03, A04, A05, A06, A10, A11, A12, A13, A20, A30, A50 | Android 8.1+ required |
| Samsung Galaxy J5/J7 (2017), Galaxy S7/S8/S9 | Only variants or updates running Android 8.1+ |
| Motorola Moto E5 Play (Go variant), E6, E7, E13, G7, G8, G9 | Android 8.1+ required |
| Xiaomi Redmi 6A, 7A, 8A, 9A, 10A, 12C, Redmi Go | Android 8.1+ required |
| Nokia 1, 1 Plus, 2.1, 2.2; Huawei Y5/Y6 (2019); other Android Go phones | Android 8.1+ required |

On Android 14+, RAM management opens system options rather than closing other apps automatically. On older versions Android may ignore requests to close background processes. Hardware readings, widget behavior and file access depend on the system and manufacturer. See [Android platform restrictions](https://developer.android.com/about/versions/14/behavior-changes-all#kill-background-processes).

En Android 14 o superior, la gestión de RAM abre opciones del sistema en lugar de cerrar otras apps automáticamente. En versiones anteriores Android puede ignorar solicitudes de cierre de procesos. Las lecturas de hardware, los widgets y el acceso a archivos dependen del sistema y fabricante.

## v1.5 Beta 13

- Ultra Performance: on-demand, explicitly selected background cleanup, optional sync pause, own-cache cleanup, and RAM/storage readings with before/after results. No apps selected by default.
- Optional animation scaling to 0.5× using an ADB-granted permission, with original settings backed up before writes and restored through Balanced. Shorter transitions improve perceived responsiveness, not CPU throughput.
- No Shizuku, AndroidX, additional dependencies or new persistent services. Android 8.1+ remains supported.
- Advanced access is optional; use only with a trusted build. This is a broad protected-settings permission, not limited by Android to animation scales. The app's implementation uses it only for the three animation settings. On a trusted computer with [Android Platform Tools](https://developer.android.com/tools/releases/platform-tools), enable USB debugging, connect and authorize the computer, then run:

```sh
adb shell pm grant cl.j2optimizer android.permission.WRITE_SECURE_SETTINGS
```

Restore via Balanced before clearing data, uninstalling or revoking the permission. To revoke:
```sh
adb shell pm revoke cl.j2optimizer android.permission.WRITE_SECURE_SETTINGS
```

Disable USB debugging when finished. Manual animation adjustment remains available without granting access. Actual compatibility and improvements require physical testing. Privileged force-stop, automatic background restrictions, debloating, ART and resolution changes are not included in this beta.

## v1.5 Beta 12

- Improved SoC detection using hardware and board identifiers; transparent model-reference fallback for verified J2 Core variants. No new advanced tools.

## v1.5 Beta 11

- Expanded offline SoC name resolver for Qualcomm Snapdragon, MediaTek Dimensity/Helio, Samsung Exynos and Google Tensor identifiers. Uses the reported commercial name when present, known chip aliases, and verified model information to resolve selected shared identifiers.
- Moto G86 / G86 Power with MT6878 resolves to MediaTek Dimensity 7300. Other devices sharing a chip identifier are shown as a processor family when the exact variant cannot be established. Unknown commercial names remain explicitly unavailable; raw identifiers are preserved.
- CPU facts use the same resolver. Duplicate hardware identifiers are hidden and the reported chip manufacturer is displayed when available.
- Consistent 12 dp spacing between major cards, buttons and summary rows; standardized back navigation on device details.
- No new permissions or dependencies. The offline reference table is not exhaustive; physical-device testing is pending.
- References: [Motorola G86 Power specifications](https://www.motorola.cl/moto-g86-power-5g/p), [Qualcomm identifiers](https://aloha.firmware.icu/ReferenceTables/QCSiliconCodenameReferenceTable.html), [MediaTek processors](https://en.wikipedia.org/wiki/List_of_MediaTek_systems_on_chips), [Google Tensor identifiers](https://en.wikipedia.org/wiki/Google_Tensor).

## v1.5 Beta 10 (retained features)

- Universal device-specific facts, generated on-device from the hardware and software exposed by Android, regardless of brand or model. No model-specific fact lists.
- Each supported section prioritizes a randomly selected fact based on detected specifications. General facts are used only when no different device-specific fact is available.
- Camera facts use the actual reported JPEG output size, aperture and video output size when available.
- The displayed device name is based on Android manufacturer/model fields. Unavailable information is not guessed. No additional permissions, identifiers, network requests or dependencies.
- Existing processor-name mappings and battery design-capacity references remain separate from the fact generator.

## v1.5 Beta 9 (historical; superseded by Beta 10)

- Personalized Did you know? facts derived locally from model, processor, available CPU cores, Android ABI, system-accessible RAM, data partition, battery readings, display mode, camera features and Android version where available.
- Historical implementation: hardware detection supported all models, but two models also had manually written examples. Beta 10 removes this distinction.
- The first fact on a supported section prefers a device-specific fact; subsequent visits randomly mix personalized and contextual general facts without immediate repeats during the activity lifetime.
- No device identifiers, personal information, network requests or additional permissions are needed for this feature.
- Fixed API 23 compatibility of camera list sorting (Galaxy Optimizer).
- References: [Android Build](https://developer.android.com/reference/android/os/Build), [MemoryInfo](https://developer.android.com/reference/android/app/ActivityManager.MemoryInfo), [Galaxy J2 Core](https://news.samsung.com/global/samsung-unveils-the-galaxy-j2-core-an-introductory-smartphone-packed-with-performance), [Galaxy A11](https://news.samsung.com/cl/la-nueva-serie-galaxy-a-ya-esta-disponible-en-el-pais).

## v1.5 Beta 8 (retained features)

- Camera specifications in Device → Cameras: front, rear and any additional camera IDs exposed by Android; reported sensor resolution, maximum JPEG resolution, aperture, focal length, flash, focus and maximum video output size.
- Camera2 metadata only: no camera opening, photo capture or CAMERA permission. Some manufacturers hide auxiliary cameras or metadata; output sizes are not guaranteed recording modes.
- Expanded 67 bilingual facts organized by section, including camera, CPU/GPU, RAM, battery, display, storage, system, maintenance, profiles, widget, applications, settings, home and device overview. One random relevant fact per visit or refresh, avoiding immediate repeats during the activity lifetime.
- Existing useful tips remain unchanged. No additional permissions or dependencies.
- [Android CameraManager](https://developer.android.com/reference/android/hardware/camera2/CameraManager) and [CameraCharacteristics](https://developer.android.com/reference/android/hardware/camera2/CameraCharacteristics).

## v1.5 Beta 7 (retained features)

- Contextual Useful tips: bulleted advice in Clean, Free RAM, Free storage, Battery, Profiles and Widget settings.
- Did you know?: one random fact per visit or refresh on Home and device detail pages (CPU/GPU, RAM, storage, display, system and battery). The immediately preceding fact is excluded during the activity lifetime.
- 19 tips and 29 facts in Spanish and English, shown below existing tools and readings. No network requests, new permissions or background services.
- Further reading: [Android memory management](https://developer.android.com/topic/performance/memory-overview), [display density](https://developer.android.com/training/multiscreen/screendensities), [Samsung heat prevention](https://www.samsung.com/us/support/troubleshoot/TSG10013287/).

## v1.5 Beta 6 (retained features)

- In-app bilingual Battery Health walkthrough with six steps, charge-counter availability, charger status, refresh button, elapsed time and charge progress.
- Session status explains missing requirements, expired sessions or inconsistent readings. No background monitoring; unplugging while the app is closed cannot be detected automatically.
- To measure: verify original capacity, plug in at 80% or below, start measurement, charge at least 20 percentage points over at least 10 minutes without unplugging, refresh and finish while still connected, then repeat during normal charging sessions. No need to charge to 100% or discharge to 0%.

## v1.5 Beta 5 (retained features)

- Battery Health: estimated maximum capacity relative to original capacity, in percent and mAh. Uses readable driver full-charge/design capacity first, then the median of up to 12 manually recorded charging sessions, then a preliminary estimate from Android's remaining charge counter at 50% charge or higher.
- Original capacity is taken from the driver when available, a small model lookup (Galaxy J2 Core/J2 Prime 2600 mAh, A11 4000 mAh, A02 5000 mAh), or a user-entered override. Typical model capacity is not a guaranteed individual battery rating.
- The session tool stores a start reading and a user-confirmed end reading after at least 20 percentage points of uninterrupted charging and 10 minutes. No background service, root or new permissions. The app cannot independently verify continuity while closed.
- Method, confidence, source and valid session count are displayed. Unsupported or implausible readings are not converted into a fictitious percentage. These are uncalibrated estimates, not a manufacturer-certified battery health measurement.
- Local history can be cleared after battery replacement.

References: [Android BatteryManager](https://developer.android.com/reference/android/os/BatteryManager), [Samsung Galaxy J2 Core](https://news.samsung.com/global/samsung-unveils-the-galaxy-j2-core-an-introductory-smartphone-packed-with-performance), [Samsung Galaxy A11](https://news.samsung.com/cl/la-nueva-serie-galaxy-a-ya-esta-disponible-en-el-pais), [Samsung Galaxy A02](https://news.samsung.com/ru/galaxy-a02-smartfon-dlya-aktivnykh-polzovateley).

## v1.5 Beta 4 (retained features)

- Minimal adaptive launcher icon, with a rounded fallback. Widget keeps transparent layout and updates silently without popup messages or inline cleanup text.
- Back navigation returns to the preceding screen, including nested cleaning and hardware screens. Returning to a file scan refreshes its results.
- Battery condition from Android and optional estimated capacity health from readable driver full/design capacity values; unavailable otherwise. The condition "Good" is not a wear percentage.
- Profiles execute actions directly and report actual display settings and sync state. Performance requests RAM cleanup, clears own cache, restores previously paused sync and can restore brightness/adjust screen timeout to 60 s. Battery life can limit brightness and timeout and optionally pause auto-sync (may delay messages/email/contact updates). Balanced restores saved changes. Screen settings require special user authorization; denied settings are reported rather than assumed successful.
- J2 Core now also includes light/dark themes and all three profiles.
- No automatic CPU overclock or forced system battery saver. RAM cleanup depends on Android. The new beta has not been physically tested.

## v1.5 Beta 3 (retained features)

- Minimal line icons and transparent, icon-first widget; RAM-only summary. The action button has a translucent background for readability.
- Select all / clear all for app lists, widget target selection and visible deletable files. File deletion still requires confirmation.
- Decimal GB, MB and KB (1 GB = 1,000,000,000 bytes); estimates still depend on Android.

- Build checks APK minimum SDK and signature verification; publishes SHA-256 checksum. Debug signing may still conflict with an older installed APK. No physical installation verification yet.

## v1.5 Beta 2 (retained features)

- Visual refresh: fixed bottom navigation with native drawn icons, circular RAM indicator, primary and secondary actions, rounded cards with clearer typography, grouped settings and refined hardware details.
- Widget typography and spacing refined; existing widget behavior and dimensions retained.
- Existing language, accent color, cleanup and hardware features preserved.
- No additional runtime dependencies or permissions. Physical-device testing pending.

## v1.5 Beta 1 (retained features)

- Redesigned Home / Clean / Device / Settings navigation with prominent direct RAM action.
- Smaller, vertically centered resizable home widget; simplified RAM-only layout for older launchers. Exact dimensions depend on the launcher. 
- One tap requests background-process cleanup on Android 13 and older without requiring a saved selection. The optional saved selection limits targets; the automatic filter excludes system apps, default launcher/keyboard and some known communication/media categories, but is not exhaustive. Background cleanup can interrupt notifications or work and may not improve RAM. Android 14+ opens management instead.
- Widget reports actual available RAM before and after, plus request count; no guaranteed gain.
- Recognizes known chip identifiers such as SDM450 (Qualcomm Snapdragon 450) and Exynos 7570; keeps raw identifier and distinguishes OS-supported ABI from CPU architecture. Binary memory units are explicitly labeled.

- Physical feedback: earlier v1.4 ran on Galaxy A11 and J2 Core but widget and usability issues were reported. v1.5 fixes require fresh physical tests.

## v1.4 Beta 2 (retained features)

- Redesigned launcher icon: rounded mint-green microchip with performance bars. Adaptive icon on Android 8+; rounded vector fallback on older supported versions. / Nuevo icono de inicio redondeado y adaptativo.
- All optimization tools, device information, color choices and widgets are retained. / Se conservan todas las funciones anteriores.

## v1.4 Beta 1 (retained features)

- Eight selectable accent colors plus the original palette. The selected color is saved locally and applies to app controls and widget action/text. Widget progress tint follows the accent on Android 12+ and stays neutral on older versions.
- Color selection uses readable light/dark variants where supported.
- Expanded bilingual device compatibility information.

## v1.3 Beta 1 (retained features)

- Native home-screen widget: used RAM, percentage, refresh and RAM management.
- Widget values are snapshots updated manually, on app entry and by Android approximately every 30 minutes. No persistent service or continuous polling.
- Optional one-tap background process cleanup on Android 13 and older, limited to explicitly saved, non-system apps. Configure the selection inside the app. In v1.3, without a saved selection the widget opened RAM management (changed in v1.5). On Android 14+, the button opens management instead. Closing processes may interrupt tasks or notifications; RAM changes do not prove improved performance.
- Interactive My device dashboard with six large summary cards. Tap CPU/GPU, RAM, storage, battery, display or system to see detailed readings; RAM, storage and battery detail screens also link to relevant maintenance actions.
- Spanish and English language selection retained, including widget text.

## v1.2 Beta 1 (retained features)

- Complete Spanish and English app interface, including confirmation dialogs. Follow the system language (Spanish or English fallback) or select a language manually; the preference is stored locally.
- My device dashboard: manufacturer/model, Android version, security patch, build, reported SoC when available, hardware identifier, available CPU cores, supported ABIs, readable CPU maximum frequencies, GPU renderer and OpenGL ES information, RAM, data partition, battery charge/temperature/voltage/current and reported cycles (Android 14+), active display resolution, refresh rate and logical density.
- Hardware readings are snapshots, not live monitoring. Restricted or unavailable data is labeled as such. Older Android versions may provide only a hardware identifier rather than the commercial SoC name. No additional permissions for hardware diagnostics.

## v1.1 Beta 1 (retained features)

- Select individual user-installed apps and request background-process termination on Android 8.1–13. No system apps are selected; Android may ignore requests or restart processes. Available RAM is measured before and after, without claiming the observed difference was caused by the app.
- Scan a selected folder for APK installers, .tmp/.temp files or files of at least 5 MB. Preview and select individual files, then confirm bulk deletion. Nothing is selected by default.
- Optional usage access to measure app cache sizes locally and open app settings for manual cache clearing.
- Clear the optimizer's own cache, with deletion results.
- RAM, storage, battery level and battery temperature diagnostics.
- No ads, network permission, background services or root.

## Compatibilidad y seguridad

Android 8.1 (API 27) or newer. Android 14+ restricts background-process termination to the caller's own app. The optimizer cannot directly erase other apps' caches or modify CPU settings. Closing apps can interrupt tasks and notifications, and may not improve performance. APK installers and temporary files may still be useful; review before deletion. Android may restrict folder access.

The app supports Spanish and English. Access to usage statistics is voluntary and used only for local storage diagnostics.

## Download / Descargar

Download the APK from [Releases](https://github.com/d3elusionn/J2-Core-Optimizer/releases). Beta builds are debug-signed; a different signing key may require uninstalling the earlier beta before installing a new one. Device testing of v1.5 Beta 2 is pending.

[GitHub Actions](https://github.com/d3elusionn/J2-Core-Optimizer/actions) builds the APK and runs Android Lint.
