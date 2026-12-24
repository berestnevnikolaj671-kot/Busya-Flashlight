<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · **🇮🇪 Gaeilge** · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lóchrann as líne éadrom, tapa agus príobháideach do Android. Gan fógraí, gan rianairí, gan anailísíocht, agus gan chead idirlín.

Tógtha le **Android Camera2 + Java** íon (gan spleáchais sheachtracha) — tosú láithreach agus méid APK an-bheag.

## Gnéithe

- **Rialú láithreach ar an tóirse LED** ag baint úsáide as API dúchasach Android `Camera2` (`setTorchMode`).
- **Giuirléid dhlúth `1×1` don scáileán baile** le scorán aon-thapála agus cnaipe *Cuir giuirléid leis* san aip (móide aicearra bioráilte mar rogha chúltaca do lainseálaithe OEM).
- **Sioncronú uathoibríoch staid** idir an aip agus an ghiuirléid trí `TorchCallback`.
- **Téamaí geala agus dorcha** a shábháiltear go háitiúil ar do ghléas.
- **31 teanga comhéadain** le tacaíocht RTL don Araibis agus don Eabhrais.
- **Príobháideacht iomlán**: gan chead `INTERNET`, gan fógraí, gan bailiú sonraí.

## Sócmhainní agus Ceadúnas

- Is saothar bunaidh ó **BusyaProject** é deilbhín na haipe (`icon.jpg` agus na comhaid PNG díorthaithe faoi `android/app/src/main/res/mipmap-*` agus `fastlane/`), atá tiomnaithe don fhearann poiblí faoi **The Unlicense**.

## Naisc

- **Cód foinseach:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Lorgaire fadhbanna:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Eisiúintí / Loga athruithe:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Údar:** BusyaProject (`support@busya.org`)

## Tógáil ón gCód Foinseach (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Nuair nach mbíonn athróga timpeallachta sínithe (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) socraithe, tógann Gradle APK eisiúna neamhshínithe atá oiriúnach do F-Droid.

Tá script thógála eile ann freisin don ghléas féin gan Gradle:

```bash
bash scripts/build-apk.sh
```

## Ceadúnas

Scaoilte isteach san fhearann poiblí faoi [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
