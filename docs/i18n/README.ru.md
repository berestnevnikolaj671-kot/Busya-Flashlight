<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | **🇷🇺 Русский** · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Лёгкий, мгновенный и полностью приватный фонарик для Android без рекламы, трекеров и интернета.

Написан на чистом **Android Camera2 + Java** без внешних библиотек — занимает минимальный объём и запускается мгновенно.

## Возможности

- **Мгновенное включение**: прямое управление светодиодной вспышкой через Android `Camera2` (`setTorchMode`).
- **Компактный виджет `1×1` на рабочий стол**: включение/выключение в одно касание с кнопкой *«Добавить виджет»* прямо в приложении (и fallback на ярлык для OEM-лаунчеров).
- **Синхронизация состояния**: приложение и виджет автоматически синхронизируются через `TorchCallback`.
- **Светлая и тёмная темы** с сохранением настроек локально на устройстве.
- **31 язык интерфейса** (включая RTL для арабского и иврита).
- **100% приватность**: нет разрешения `INTERNET`, нет рекламы, нет аналитики и сбора данных.

## Ресурсы и авторство

- Иконка приложения (`icon.jpg` и сгенерированные из неё PNG-иконки в `android/app/src/main/res/mipmap-*` и `fastlane/`) — авторская графика проекта **BusyaProject**, переданная в общественное достояние под лицензией **The Unlicense**.

## Ссылки

- **Исходный код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Трекер ошибок:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Релизы / история изменений:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Сборка из исходников (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Если переменные окружения для подписи (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) не заданы, Gradle собирает неподписанный release APK, подходящий для F-Droid.

Также доступен альтернативный скрипт сборки прямо на устройстве без Gradle:

```bash
bash scripts/build-apk.sh
```

## Лицензия

Проект передан в общественное достояние под лицензией [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
