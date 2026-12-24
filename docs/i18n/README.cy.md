<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · **🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg** · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Fflacholau all-lein ysgafn, cyflym ac sy'n rhoi preifatrwydd yn gyntaf ar gyfer Android. Dim hysbysebion, dim olrheinwyr, dim dadansoddeg, a dim caniatâd rhyngrwyd.

Wedi'i adeiladu gydag **Android Camera2 + Java** pur (dim dibyniaethau allanol) — cychwyniad ar unwaith ac ôl troed APK bychan iawn.

## Nodweddion

- **Rheolaeth LED ar unwaith** gan ddefnyddio'r API brodorol Android `Camera2` (`setTorchMode`).
- **Teclyn sgrin gartref cryno `1×1`** gyda switsh un-tap a botwm *Ychwanegu teclyn* yn yr ap (a llwybr byr wedi'i binio fel opsiwn wrth gefn ar gyfer lanswyr OEM).
- **Cydamseru cyflwr yn awtomatig** rhwng yr ap a'r teclyn trwy `TorchCallback`.
- **Themâu golau a thywyll** wedi'u cadw'n lleol ar eich dyfais.
- **31 iaith rhyngwyneb** gyda chefnogaeth RTL ar gyfer Arabeg a Hebraeg.
- **Preifatrwydd llwyr**: dim caniatâd `INTERNET`, dim hysbysebion, dim casglu data.

## Asedau a Trwydded

- Mae eicon yr ap (`icon.jpg` a'r ffeiliau PNG deilliadol yn `android/app/src/main/res/mipmap-*` a `fastlane/`) yn waith celf gwreiddiol gan **BusyaProject**, wedi'i gyflwyno i'r parth cyhoeddus o dan **The Unlicense**.

## Dolenni

- **Cod ffynhonnell:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Olrhain problemau:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Rhyddhadau / Cofnod newidiadau:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Awdur:** BusyaProject (`support@busya.org`)

## Adeiladu o'r Cod Ffynhonnell (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Pan nad yw newidynnau amgylchedd llofnodi (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) wedi'u gosod, mae Gradle yn adeiladu APK rhyddhau heb ei lofnodi sy'n addas ar gyfer F-Droid.

Mae sgript adeiladu amgen ar y ddyfais heb Gradle hefyd wedi'i chynnwys:

```bash
bash scripts/build-apk.sh
```

## Trwydded

Wedi'i ryddhau i'r parth cyhoeddus o dan [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
