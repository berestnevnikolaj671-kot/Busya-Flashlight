<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · **🇲🇰 Македонски** · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Лесна, брза и целосно приватна офлајн батериска ламба за Android. Без реклами, без следачи, без аналитика и без дозвола за интернет.

Изградена со чист **Android Camera2 + Java** (без надворешни зависности) — моментално вклучување и минимална големина на APK.

## Можноста

- **Моментална контрола на LED светилката** преку нативниот Android `Camera2` API (`setTorchMode`).
- **Компактен виџет `1×1` за почетниот екран** со вклучување/исклучување со еден допир и копче *Додај виџет* во апликацијата (плус резервна прикачена кратенка за OEM-лансери).
- **Автоматска синхронизација на состојбата** помеѓу апликацијата и виџетот преку `TorchCallback`.
- **Светла и темна тема** зачувани локално на вашиот уред.
- **31 јазик на интерфејсот** со RTL поддршка за арапски и хебрејски.
- **Целосна приватност**: нема дозвола `INTERNET`, нема реклами, нема собирање податоци.

## Ресурси и лиценца

- Иконата на апликацијата (`icon.jpg` и изведените PNG-датотеки во `android/app/src/main/res/mipmap-*` и `fastlane/`) е оригинално дело на **BusyaProject**, посветено на јавната сопственост под **The Unlicense**.

## Врски

- **Изворен код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Следење проблеми:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Изданија / Дневник на промени:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Градење од изворен код (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Кога променливите на околината за потпишување (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) не се поставени, Gradle гради непотпишан release APK погоден за F-Droid.

Вклучена е и алтернативна скрипта за градење директно на уредот без Gradle:

```bash
bash scripts/build-apk.sh
```

## Лиценца

Објавено во јавна сопственост под [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
