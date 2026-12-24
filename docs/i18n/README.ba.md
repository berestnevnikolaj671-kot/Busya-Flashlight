<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · **🇷🇺 Башҡортса** · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android өсөн еңел, тиҙ һәм тулыһынса хосуси оффлайн фонарь. Рекламаһыҙ, трекерҙарһыҙ, аналитикаһыҙ һәм интернетҡа рөхсәтһеҙ.

Тышҡы бәйлелекһеҙ саф **Android Camera2 + Java** телендә яҙылған — шунда уҡ эшләй башлай һәм APK күләме бик бәләкәй.

## Мөмкинлектәр

- **LED фонарҙы шунда уҡ контролләү**: натив Android `Camera2` API (`setTorchMode`) аша туранан-тура эшләй.
- **Эш өҫтәле өсөн компакт `1×1` виджет**: бер баҫыу менән ҡабыҙыу/һүндереү һәм ҡушымта эсендә *«Виджет өҫтәү»* төймәһе (OEM-лаунчерҙар өсөн беркетелгән ярлыҡ резервы менән).
- **Торошто автоматик синхронлаштырыу**: ҡушымта менән виджет `TorchCallback` аша синхронлаша.
- **Яҡты һәм ҡараңғы темалар**: көйләүҙәр ҡоролмала локаль һаҡлана.
- **Интерфейстың 31 теле**: ғәрәп һәм иврит телдәре өсөн RTL ярҙамы менән.
- **Тулы хосусилыҡ**: `INTERNET` рөхсәте юҡ, реклама юҡ, мәғлүмәт йыйылмай.

## Ресурстар һәм лицензия

- Ҡушымта иконкаһы (`icon.jpg` һәм `android/app/src/main/res/mipmap-*` менән `fastlane/` эсендәге PNG-файлдар) — **BusyaProject** авторлыҡ графикаһы, **The Unlicense** буйынса йәмәғәт милкенә тапшырылған.

## Һылтанмалар

- **Сығанаҡ код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Хаталар трекеры:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Сығарылыштар / үҙгәрештәр тарихы:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Сығанаҡтарҙан йыйыу (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Ҡул ҡуйыу мөхит үҙгәреүсәндәре (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) күрһәтелмәһә, Gradle F-Droid өсөн яраҡлы ҡул ҡуйылмаған release APK йыя.

Gradle-һыҙ туранан-тура ҡоролмала йыйыу өсөн альтернатив скрипт та бар:

```bash
bash scripts/build-apk.sh
```

## Лицензия

[The Unlicense](../../LICENSE) лицензияһы буйынса йәмәғәт милкенә тапшырылған.

*By BusyaTM — protect your privacy.*
