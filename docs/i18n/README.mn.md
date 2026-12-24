<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · **🇲🇳 Монгол** · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android-д зориулсан хөнгөн, хурдан, нууцлалд суурилсан оффлайн гар чийдэн. Зар сурталчилгаагүй, мөрдөгчгүй, аналитикгүй, интернэтийн зөвшөөрөлгүй.

Гадны сан ашиглаагүй цэвэр **Android Camera2 + Java** дээр бүтээгдсэн — тэр даруй асч, APK хэмжээ маш бага.

## Боломжууд

- **LED чийдэнг тэр даруй удирдах**: уугуул Android `Camera2` API (`setTorchMode`) ашиглана.
- **Үндсэн дэлгэцийн авсаархан `1×1` виджет**: нэг товшилтоор асаах/унтраах ба апп доторх *Виджет нэмэх* товч (OEM эхлүүлэгчдэд зориулсан тогтоосон товчлолын нөөцтэй).
- **Төлөвийн автомат синк**: апп болон виджет `TorchCallback`-оор хоорондоо автоматаар таарна.
- **Цайвар ба бараан загвар**: төхөөрөмж дээр орон нутагт хадгалагдана.
- **Интерфейсийн 31 хэл**: араб, еврей хэлэнд RTL дэмжлэгтэй.
- **Бүрэн нууцлал**: `INTERNET` зөвшөөрөлгүй, зар сурталчилгаагүй, өгөгдөл цуглуулдаггүй.

## Нөөц ба лиценз

- Аппликейшны дүрс (`icon.jpg` болон `android/app/src/main/res/mipmap-*`, `fastlane/` доторх PNG файлууд) нь **BusyaProject**-ийн эх бүтээл бөгөөд **The Unlicense** нөхцөлөөр нийтийн өмчид шилжүүлсэн.

## Холбоосууд

- **Эх код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Алдаа мэдээлэх:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Хувилбарууд / Өөрчлөлтийн бүртгэл:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Зохиогч:** BusyaProject (`support@busya.org`)

## Эх кодоос угсрах (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Гарын үсгийн орчны хувьсагчид (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) тохируулаагүй үед Gradle нь F-Droid-д тохирсон гарын үсэггүй release APK үүсгэнэ.

Мөн Gradle-гүйгээр төхөөрөмж дээр шууд угсрах скрипт дагалдана:

```bash
bash scripts/build-apk.sh
```

## Лиценз

[The Unlicense](../../LICENSE) лицензээр нийтийн өмчид гаргасан.

*By BusyaTM — protect your privacy.*
