<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · **🇸🇰 Slovenčina** · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Ľahké, rýchle a na súkromie zamerané offline svietidlo pre Android. Žiadne reklamy, žiadne sledovanie, žiadna analytika a žiadne povolenie na internet.

Vytvorené v čistom **Android Camera2 + Java** (nulové externé závislosti) — okamžité spustenie a minimálna veľkosť APK.

## Funkcie

- **Okamžité ovládanie LED baterky** cez natívne API Android `Camera2` (`setTorchMode`).
- **Kompaktný widget `1×1` na domovskú obrazovku** s prepínaním jedným ťuknutím a tlačidlom *Pridať widget* v aplikácii (plus pripnutou skratkou ako zálohou pre OEM spúšťače).
- **Automatická synchronizácia stavu** medzi aplikáciou a widgetom cez `TorchCallback`.
- **Svetlý a tmavý motív** ukladaný lokálne v zariadení.
- **31 jazykov rozhrania** vrátane podpory RTL pre arabčinu a hebrejčinu.
- **Úplné súkromie**: bez povolenia `INTERNET`, bez reklám, bez zberu údajov.

## Zdroje a licencia

- Ikona aplikácie (`icon.jpg` a odvodené súbory PNG v `android/app/src/main/res/mipmap-*` a `fastlane/`) je pôvodné dielo **BusyaProject**, venované verejnej doméne pod **The Unlicense**.

## Odkazy

- **Zdrojový kód:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Sledovanie problémov:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Vydania / Zoznam zmien:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autor:** BusyaProject (`support@busya.org`)

## Zostavenie zo zdrojového kódu (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Ak nie sú nastavené premenné prostredia na podpisovanie (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`), Gradle zostaví nepodpísaný release APK vhodný pre F-Droid.

K dispozícii je aj alternatívny skript na zostavenie priamo v zariadení bez Gradle:

```bash
bash scripts/build-apk.sh
```

## Licencia

Zverejnené vo verejnej doméne pod [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
