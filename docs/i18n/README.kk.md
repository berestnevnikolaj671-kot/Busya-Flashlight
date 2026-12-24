<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · **🇰🇿 Қазақша** · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android-қа арналған жеңіл, жылдам және толығымен құпия оффлайн шам. Жарнамасыз, трекерлерсіз, аналитикасыз және интернет рұқсатынсыз.

Сыртқы тәуелділіксіз таза **Android Camera2 + Java** тілінде жазылған — лезде іске қосылады және APK көлемі өте шағын.

## Мүмкіндіктер

- **LED шамды лезде басқару**: нативті Android `Camera2` API (`setTorchMode`) арқылы.
- **Басты экранға арналған ықшам `1×1` виджет**: бір түртумен қосу/өшіру және қолданбадағы *«Виджет қосу»* батырмасы (OEM-лаунчерлерге арналған бекітілген таңбаша резервімен).
- **Күйді автоматты синхрондау**: қолданба мен виджет `TorchCallback` арқылы синхрондалады.
- **Ашық және қараңғы тақырыптар**: баптаулар құрылғыда локальды сақталады.
- **Интерфейстің 31 тілі**: араб және иврит тілдеріне арналған RTL қолдауымен.
- **Толық құпиялылық**: `INTERNET` рұқсаты жоқ, жарнама жоқ, деректер жиналмайды.

## Ресурстар және лицензия

- Қолданба белгішесі (`icon.jpg` және `android/app/src/main/res/mipmap-*` пен `fastlane/` ішіндегі туынды PNG файлдары) — **BusyaProject** авторлық туындысы, **The Unlicense** лицензиясы бойынша қоғамдық игілікке берілген.

## Сілтемелер

- **Бастапқы код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Қателер трекері:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Шығарылымдар / өзгерістер журналы:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Бастапқы кодтан жинау (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Қол қою орта айнымалылары (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) орнатылмаса, Gradle F-Droid үшін жарамды қол қойылмаған release APK жинайды.

Gradle-сіз тікелей құрылғыда жинауға арналған балама скрипт те бар:

```bash
bash scripts/build-apk.sh
```

## Лицензия

[The Unlicense](../../LICENSE) лицензиясы бойынша қоғамдық игілікке жарияланған.

*By BusyaTM — protect your privacy.*
