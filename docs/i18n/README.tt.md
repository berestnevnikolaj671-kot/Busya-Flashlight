<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · **🇷🇺 Татарча** · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android өчен җиңел, тиз һәм тулысынча хосусый оффлайн фонарь. Рекламасыз, трекерларсыз, аналитикасыз һәм интернетка рөхсәтсез.

Тышкы бәйлелексез чиста **Android Camera2 + Java** телендә язылган — мизгел эчендә эшли башлый һәм бик кечкенә APK күләменә ия.

## Мөмкинлекләр

- **LED фонарь белән мизгел эчендә идарә итү**: натив Android `Camera2` API (`setTorchMode`) аша турыдан-туры эшли.
- **Эш өстәле өчен компакт `1×1` виджет**: бер кагылу белән кабызу/сүндерү һәм кушымта эчендә *«Виджет өстәү»* төймәсе (OEM-лаунчерлар өчен беркетелгән ярлык резервы белән).
- **Торышны автоматик синхронлаштыру**: кушымта һәм виджет `TorchCallback` аша синхронлаша.
- **Якты һәм караңгы темалар**: көйләүләр җайланмада локаль саклана.
- **Интерфейсның 31 теле**: гарәп һәм иврит телләре өчен RTL ярдәме белән.
- **Тулы хосусыйлык**: `INTERNET` рөхсәте юк, реклама юк, мәгълүмат җыелмый.

## Ресурслар һәм лицензия

- Кушымта иконкасы (`icon.jpg` һәм `android/app/src/main/res/mipmap-*` белән `fastlane/` эчендәге PNG-файллар) — **BusyaProject** авторлык графикасы, **The Unlicense** буенча иҗтимагый байлыкка тапшырылган.

## Сылтамалар

- **Чыганак код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Хаталар трекеры:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Чыгарылышлар / үзгәрешләр тарихы:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Чыганаклардан җыю (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Имзалау тирәлек үзгәрүчәннәре (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) күрсәтелмәсә, Gradle F-Droid өчен яраклы имзаланмаган release APK җыя.

Gradle-сыз турыдан-туры җайланмада җыю өчен альтернатив скрипт та бар:

```bash
bash scripts/build-apk.sh
```

## Лицензия

[The Unlicense](../../LICENSE) лицензиясе буенча иҗтимагый байлыкка тапшырылган.

*By BusyaTM — protect your privacy.*
