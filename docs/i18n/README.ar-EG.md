<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · **🇪🇬 مصري** · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya™ Flashlight

تطبيق كشاف خفيف وسريع وبيهتم بالخصوصية لأجهزة Android وبيشتغل من غير نت. مفيش إعلانات، مفيش تتبع، مفيش تحليلات، ومبيطلبش صلاحية إنترنت خالص.

مبني بـ **Android Camera2 + Java** صافي (من غير أي مكتبات خارجية) — بيفتح في لحظة وحجم الـ APK صغير جداً.

## المميزات

- **تشغيل فوري لكشاف LED** باستخدام واجهة Android `Camera2` الأصلية (`setTorchMode`).
- **ويدجت صغير `1×1` للشاشة الرئيسية** بيشتغل وبيطفي بلمسة واحدة ومعاه زرار *إضافة ويدجت* جوه التطبيق (واختصار متثبت كحل بديل للانشرات الشركات).
- **مزامنة أوتوماتيك للحالة** بين التطبيق والويدجت عن طريق `TorchCallback`.
- **ثيم فاتح وثيم غامق** بيتحفظوا محلياً على جهازك.
- **31 لغة للواجهة** مع دعم الكتابة من اليمين للشمال (RTL) للعربي والعبري.
- **خصوصية كاملة**: مفيش صلاحية `INTERNET`، مفيش إعلانات، ومفيش أي جمع بيانات.

## الملفات والترخيص

- أيقونة التطبيق (`icon.jpg` وملفات الـ PNG اللي طالعة منها في `android/app/src/main/res/mipmap-*` و`fastlane/`) شغل أصلي من **BusyaProject**، ومطروح للملكية العامة تحت **The Unlicense**.

## الروابط

- **الكود المصدري:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **تتبع المشاكل:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **الإصدارات / سجل التغييرات:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **المطور:** BusyaProject (`support@busya.org`)

## البناء من السورس (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

لو متغيرات بيئة التوقيع (`KEYSTORE_FILE`، `KEYSTORE_PASSWORD`، `KEY_ALIAS`، `KEY_PASSWORD`) مش متضبطة، Gradle بيبني ملف APK مش متوقّع مناسب لـ F-Droid.

وكمان فيه سكريبت بديل للبناء على الموبايل نفسه من غير Gradle:

```bash
bash scripts/build-apk.sh
```

## الرخصة

موجود في الملكية العامة تحت رخصة [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*

</div>
