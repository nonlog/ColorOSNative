# ColorOS Native

[简体中文](README.zh-CN.md)

Native Android 17 Material 3 Expressive UI restoration and system-wide typography engine for ColorOS 17, built on Modern Xposed (`libxposed` API 102).

## Features

### Status Bar
- **Stacked Dual-SIM Signal**: Compact Android 17 dual-row stacked mobile signal bars with reactive `isStackableMode` override on parallel-SIM devices.
- **Network Type Positioning & Vector Glyphs**: Optional left-of-signal `5G` / `LTE` placement and crisp vector network indicators (or isolated rounded sans-serif rendering) immune to custom system fonts.
- **Native Status Bar Icons & Icon Packs**: Built-in Android 17 vector icons for Wi-Fi, Bluetooth, DND, alarm, and headset battery with live `.apk` / `.zip` icon pack import.
- **Capsule Battery**: Android 17 horizontal battery capsule with embedded percentage and neighbor-aware optical spacing.
- **Live Updates**: Android 17 status bar ongoing chips for calls, screen recording, and promoted notifications, with pure native or intelligent Fluid Cloud fallback modes.
- **Monochrome Notification Icons**: Tinted Material status bar small icons.

### Quick Settings & Notifications
- **Android 17 Quick Settings**: Compose Quick Settings panel with hardware frosted backdrop blur, 120 Hz fling physics, and expandable inline detail sheets for Internet, Bluetooth, Audio Output, Modes, Flashlight, and Privacy.
- **Material 3 Expressive Notification Cards**: Grouped `28dp` / `4dp` joined notification cards across the Notification Shade, flat unstacked Lockscreen list, and Heads-Up Banners, with magnetic swipe dismiss, M3 action pills, and dynamic overflow `NotificationShelf`.
- **Native Lockscreen Media & Waveform Seekbar**: Stock Android 17 Compose media player on the Lockscreen with an optional animated squiggly waveform progress bar and support for switching between multiple audio sources left and right.
- **Notification Channel Sheet & Bubbles**: Stock Android long-press notification channel controls and framework conversation bubble support.

### System Interaction & Charging
- **Back Gesture Pill**: Android 17 Material 3 Expressive floating edge back-gesture arrow and threshold haptics without interfering with OEM navigation commit.
- **Volume Dialog, Power Menu & Overlays**: Stock Android floating volume dialog (with scale control and QS auto-hide), `GlobalActions` power sheet, bottom-left clipboard preview overlay, `FloatingToolbar` text selection menu, `ChooserActivity` Sharesheet, and native input method switcher.
- **Settings Dynamic Palette**: Preserves Material You dynamic Monet colors across Settings and system Bluetooth/permission sheets.
- **Charging Feedback**: Stock wired charging surface ripple animation and charging audio cue.

### System Typography
- **Unified or Per-Slot Font Replacement**: Replace Chinese and Latin together using a single full-coverage or variable font (up to 256 MB), or configure Chinese, Latin, Monospace, and Emoji slots independently.
- **OEM Font Hijack Suppression**: Blocks ColorOS forced font overrides and faux-bold weight synthesis while preserving native fallback chains.
- **Isolated Namespace & System Mounts**: Optional `fonts.xml` bind-mounting for isolated WebView/browser processes, KernelSU / Magisk `/system/fonts` overlay sync, and native `libcoloros_font_bridge.so` runtime support.

## Requirements & LSPosed Scopes

- **OS**: ColorOS 17 (Android 17, `arm64-v8a`)
- **Framework**: Root (KernelSU / Magisk) + LSPosed supporting `libxposed` API 102
- **Recommended Scopes**:
  - `android` (System Framework)
  - `com.android.systemui` (System UI)
  - `com.android.settings` (Settings)
  - `com.oplus.wirelesssettings` (Wireless Settings)
  - `com.android.intentresolver` (Sharesheet)

## Building

Local release builds produce an unsigned APK. Only the `main` CI workflow signs `ColorOSNative-release-apk`. The release certificate SHA-256 fingerprint is `996462305ace4be3de7551d522fa3cfd72a0bf2ae9d0c85a1aed529a70fb0a02`.

```bash
./gradlew :app:assembleRelease
```

Requires JDK 17 and Android SDK 37. When Android NDK and CMake are present in the SDK directory, the native font bridge (`libcoloros_font_bridge.so`) is compiled automatically for `arm64-v8a`.

### KernelSU / Magisk RRO Companion Module

`ksu-rro/` contains static Runtime Resource Overlays (`oplus`, `com.android.settings`, `com.oplus.wirelesssettings`) packaged as a companion KernelSU / Magisk module for system Material You palette and floating toolbar/toast styling:

```powershell
# Windows
./ksu-rro/build-ksu-rro.ps1
```

```bash
# Linux / macOS / CI
./ksu-rro/build-ksu-rro.sh
```

The built module archive is output to `ksu-rro/dist/ColorOSNative-RRO-*.zip`.

## Acknowledgements

Thanks to the following open-source projects for their ideas and inspiration:

- [ONextBox](https://github.com/MiToverG422/ONextBox)
- [coloros-mod](https://github.com/rikumi/coloros-mod)
- [Amalor](https://github.com/AcardiaX/Amalor)

## License

Released under the [GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.html).
