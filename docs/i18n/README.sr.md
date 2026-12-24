<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · **🇷🇸 Српски** · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Лагана, брза и потпуно приватна офлајн батеријска лампа за Android. Без реклама, без праћења, без аналитике и без дозволе за интернет.

Израђена у чистом **Android Camera2 + Java** (без спољних зависности) — тренутно покретање и минимална величина APK-а.

## Функције

- **Тренутна контрола LED светла** преко изворног Android `Camera2` API-ја (`setTorchMode`).
- **Компактан виџет `1×1` за почетни екран** са прекидачем на један додир и дугметом *Додај виџет* у апликацији (и закаченом пречицом као резервом за OEM покретаче).
- **Аутоматска синхронизација стања** између апликације и виџета преко `TorchCallback`.
- **Светла и тамна тема** сачуване локално на уређају.
- **31 језик интерфејса** уз RTL подршку за арапски и хебрејски.
- **Потпуна приватност**: нема дозволе `INTERNET`, нема реклама, нема прикупљања података.

## Ресурси и лиценца

- Икона апликације (`icon.jpg` и изведени PNG фајлови у `android/app/src/main/res/mipmap-*` и `fastlane/`) је оригинално дело **BusyaProject**, предато у јавно власништво под **The Unlicense**.

## Линкови

- **Изворни код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Праћење проблема:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Издања / Дневник промена:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Аутор:** BusyaProject (`support@busya.org`)

## Компајлирање из изворног кода (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Када променљиве окружења за потписивање (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) нису постављене, Gradle прави непотписани release APK погодан за F-Droid.

Укључена је и алтернативна скрипта за прављење директно на уређају без Gradle-а:

```bash
bash scripts/build-apk.sh
```

## Лиценца

Објављено у јавно власништво под [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
