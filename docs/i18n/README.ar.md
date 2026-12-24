<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · **🇸🇦 العربية** · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya™ Flashlight

تطبيق مصباح يدوي خفيف وسريع ويركّز على الخصوصية لأجهزة Android ويعمل دون إنترنت. بلا إعلانات، بلا متعقبات، بلا تحليلات، ومن دون إذن الوصول إلى الإنترنت.

مبني بلغة **Android Camera2 + Java** الخالصة (دون أي مكتبات خارجية) — تشغيل فوري وحجم APK صغير جداً.

## الميزات

- **تحكم فوري بمصباح LED** باستخدام واجهة Android `Camera2` الأصلية (`setTorchMode`).
- **أداة مصغّرة (Widget) للشاشة الرئيسية بحجم `1×1`** للتشغيل والإيقاف بلمسة واحدة، مع زر *إضافة أداة* داخل التطبيق (واختصار مثبّت كخيار بديل لمُشغلات الشركات المصنّعة).
- **مزامنة تلقائية للحالة** بين التطبيق والأداة عبر `TorchCallback`.
- **سمتان فاتحة وداكنة** تُحفظان محلياً على جهازك.
- **31 لغة واجهة** مع دعم الاتجاه من اليمين إلى اليسار (RTL) للعربية والعبرية.
- **خصوصية كاملة**: لا يوجد إذن `INTERNET`، ولا إعلانات، ولا جمع للبيانات.

## الأصول والترخيص

- أيقونة التطبيق (`icon.jpg` وملفات PNG المشتقة منها في `android/app/src/main/res/mipmap-*` و`fastlane/`) عمل أصلي من **BusyaProject**، مخصص للملكية العامة بموجب **The Unlicense**.

## الروابط

- **الشيفرة المصدرية:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **متتبع المشكلات:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **الإصدارات / سجل التغييرات:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **المطور:** BusyaProject (`support@busya.org`)

## البناء من المصدر (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

عند عدم تعيين متغيرات بيئة التوقيع (`KEYSTORE_FILE`، `KEYSTORE_PASSWORD`، `KEY_ALIAS`، `KEY_PASSWORD`)، يبني Gradle ملف APK إصداراً غير موقّع مناسب لـ F-Droid.

كما يتوفر نص برمجي بديل للبناء مباشرة على الجهاز من دون Gradle:

```bash
bash scripts/build-apk.sh
```

## الرخصة

صادر في الملكية العامة بموجب [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*

</div>
