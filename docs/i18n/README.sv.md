<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · **🇸🇪 Svenska** · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lätt, snabb och integritetsfokuserad offline-ficklampa för Android. Inga annonser, inga spårare, ingen analys och ingen internetbehörighet.

Byggd med ren **Android Camera2 + Java** (inga externa beroenden) — omedelbar start och minimal APK-storlek.

## Funktioner

- **Omedelbar LED-ficklampestyrning** via den inbyggda Android-API:n `Camera2` (`setTorchMode`).
- **Kompakt `1×1`-hemskärmswidget** med av/på med ett tryck och en *Lägg till widget*-knapp i appen (samt fäst genväg som reservlösning för OEM-launchers).
- **Automatisk statussynkronisering** mellan app och widget via `TorchCallback`.
- **Ljust och mörkt tema** som sparas lokalt på enheten.
- **31 gränssnittsspråk** med RTL-stöd för arabiska och hebreiska.
- **Fullständig integritet**: ingen `INTERNET`-behörighet, inga annonser, ingen datainsamling.

## Resurser och licens

- Appikonen (`icon.jpg` och härledda PNG-filer under `android/app/src/main/res/mipmap-*` och `fastlane/`) är originalgrafik av **BusyaProject**, överlåten till public domain under **The Unlicense**.

## Länkar

- **Källkod:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Problemspårare:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Utgåvor / Ändringslogg:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Upphovsman:** BusyaProject (`support@busya.org`)

## Bygg från källkod (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

När signeringsvariabler (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) inte är satta bygger Gradle en osignerad release-APK som passar för F-Droid.

Ett alternativt byggskript direkt på enheten utan Gradle ingår också:

```bash
bash scripts/build-apk.sh
```

## Licens

Släppt i public domain under [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
