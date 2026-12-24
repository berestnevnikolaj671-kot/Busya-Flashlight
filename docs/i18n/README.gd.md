<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · **🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig** · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lòchran far-loidhne aotrom, luath agus prìobhaideach airson Android. Gun sanasan, gun luchd-leantainn, gun anailis, agus gun chead eadar-lìon.

Air a thogail le **Android Camera2 + Java** fìor-ghlan (gun eisimeileachd bhon taobh a-muigh) — tòiseachadh sa bhad agus APK glè bheag.

## Feartan

- **Smachd sa bhad air an lòchran LED** leis an API thùsail Android `Camera2` (`setTorchMode`).
- **Widget dachaigh teann `1×1`** le suidse aon-thap agus putan *Cuir widget ris* san aplacaid (agus ath-ghoirid prìnte mar roghainn cùl-taic airson lannsair OEM).
- **Sioncronachadh fèin-ghluasadach air an staid** eadar an aplacaid agus an widget tro `TorchCallback`.
- **Cuspairean solais is dorcha** air an sàbhaladh gu h-ionadail air an inneal agad.
- **31 cànan eadar-aghaidh** le taic RTL airson Arabais is Eabhra.
- **Prìobhaideachd iomlan**: gun chead `INTERNET`, gun sanasan, gun chruinneachadh dàta.

## Goireasan agus Ceadachas

- Tha ìomhaigh na h-aplacaid (`icon.jpg` agus na faidhlichean PNG fo `android/app/src/main/res/mipmap-*` agus `fastlane/`) na h-obair thùsail le **BusyaProject**, air a coisrigeadh don raon phoblach fo **The Unlicense**.

## Ceanglaichean

- **Còd tùsail:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Lorgaire chùisean:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Sgaoilidhean / Clàr atharrachaidhean:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Ùghdar:** BusyaProject (`support@busya.org`)

## Togail bhon Chòd Thùsail (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Nuair nach eil caochladairean àrainneachd soidhnidh (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) air an suidheachadh, togaidh Gradle APK sgaoilidh gun shoidhne a tha freagarrach airson F-Droid.

Tha sgriobt togail eile ann cuideachd airson an inneil fhèin gun Gradle:

```bash
bash scripts/build-apk.sh
```

## Ceadachas

Air a leigeil a-mach don raon phoblach fo [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
