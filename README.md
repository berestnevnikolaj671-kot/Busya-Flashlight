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

Released into the public domain under [The Unlicense](LICENSE).

---

# Busya™ Flashlight (Русский)

Лёгкий, мгновенный и полностью приватный фонарик для Android без рекламы, трекеров и интернета.

Написан на чистом **Android Camera2 + Java** без внешних библиотек — занимает минимальный объём и запускается мгновенно.

## Возможности

- **Мгновенное включение**: прямое управление светодиодной вспышкой через Android `Camera2` (`setTorchMode`).
- **Компактный виджет `1×1` на рабочий стол**: включение/выключение в одно касание с кнопкой *«Добавить виджет»* прямо в приложении (и fallback на ярлык для OEM-лаунчеров).
- **Синхронизация состояния**: приложение и виджет автоматически синхронизируются через `TorchCallback`.
- **31 язык интерфейса** (включая RTL для арабского и иврита).
- **Светлая и тёмная темы** с сохранением настроек на устройстве.
- **100% приватность**: нет разрешения `INTERNET`, нет рекламы, нет аналитики.

## Ресурсы и авторство

- Иконка приложения (`icon.jpg` и сгенерированные из неё PNG-иконки в `android/app/src/main/res/mipmap-*` и `fastlane/`) — авторская графика проекта **BusyaProject**, распространяется под лицензией **The Unlicense**.

## Ссылки

- **Исходный код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Трекер ошибок:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Релизы / история изменений:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Лицензия

Проект распространяется под лицензией [The Unlicense](LICENSE).

*By BusyaTM — protect your privacy.*
