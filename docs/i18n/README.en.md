<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · **🇬🇧 English** · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lightweight, fast, and privacy-first offline flashlight for Android. No ads, no trackers, no analytics, and no internet permission.

Built with pure **Android Camera2 + Java** (zero external dependencies) — instant startup and tiny APK footprint.

## Features

- **Instant LED torch control** using the native Android `Camera2` API (`setTorchMode`).
- **Compact `1×1` home-screen widget** with one-tap toggle and in-app pinning (*Add widget* button + pinned shortcut fallback for OEM launchers).
- **Automatic state sync** between the app and widget via `TorchCallback`.
- **Light and dark themes** persisted locally on your device.
- **31 interface languages** with RTL support for Arabic and Hebrew.
- **Complete privacy**: no `INTERNET` permission, no ads, no data collection.

## Assets & License

- The app icon (`icon.jpg` and derived PNGs under `android/app/src/main/res/mipmap-*` and `fastlane/`) is original artwork by **BusyaProject**, dedicated to the public domain under **The Unlicense**.

## Links

- **Source code:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Issue tracker:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Releases / Changelog:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Author:** BusyaProject (`support@busya.org`)

## Build from Source (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

When signing environment variables (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) are not set, Gradle builds an unsigned release APK suitable for F-Droid.

An alternative on-device build script without Gradle is also included:

```bash
bash scripts/build-apk.sh
```

## License

Released into the public domain under [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
