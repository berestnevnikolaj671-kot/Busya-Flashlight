<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · **🇫🇴 Føroyskt** · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lætt, skjót og privatlivsvinarlig uttan-net-lummalykt til Android. Ongar lýsingar, ongir sporerar, ongin greining og einki alnótsloyvi.

Bygd við reinum **Android Camera2 + Java** (einki uttanhýsis tilfar) — skjót byrjan og lítil APK-fíla.

## Eginleikar

- **Løtustýrd LED-lummalykt** við upprunaliga Android `Camera2` API (`setTorchMode`).
- **Tætt `1×1` heimaskíggja-widget** við eitt-trýsts skifti og *Legg widget afturat* knøtti í appini (og festur snarvegur sum varaloysn til OEM-startarar).
- **Sjálvvirkandi samstilling av støðu** millum app og widget við `TorchCallback`.
- **Ljóst og myrkt tema**, sum verða goymd lokalt á eindini.
- **31 mál í markamótinum** við RTL-stuðli fyri arabiskt og hebraiskt.
- **Fullkomið privatlív**: einki `INTERNET`-loyvi, ongar lýsingar, ongin dátusavnan.

## Tilfeingi og loyvi

- App-ikonið (`icon.jpg` og PNG-fílurnar undir `android/app/src/main/res/mipmap-*` og `fastlane/`) er upprunaligt verk frá **BusyaProject**, latið almenninginum undir **The Unlicense**.

## Leinki

- **Keldukota:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Feilameldari:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Útgávur / Broytingaryvirlit:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Høvundur:** BusyaProject (`support@busya.org`)

## Byggja úr keldukotu (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Tá undirskrifts-umhvørvisvariablar (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) ikki eru ásettir, byggir Gradle eina óundirskrivaða release-APK, sum passar til F-Droid.

Eitt annað skript til at byggja beinleiðis á eindini uttan Gradle fylgir eisini við:

```bash
bash scripts/build-apk.sh
```

## Loyvi

Latið almenninginum undir [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
