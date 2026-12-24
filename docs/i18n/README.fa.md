<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · **🇮🇷 فارسی** · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

<div dir="rtl">

# Busya™ Flashlight

چراغ‌قوه آفلاین سبک، سریع و متمرکز بر حریم خصوصی برای Android. بدون تبلیغات، بدون ردیاب، بدون ابزار تحلیل و بدون دسترسی به اینترنت.

ساخته‌شده با **Android Camera2 + Java** خالص (بدون هیچ وابستگی خارجی) — اجرای آنی و حجم بسیار کم APK.

## ویژگی‌ها

- **کنترل فوری چراغ LED** با استفاده از رابط بومی Android `Camera2` (`setTorchMode`).
- **ویجت فشرده `1×1` صفحه اصلی** با روشن و خاموش کردن با یک لمس و دکمه *افزودن ویجت* داخل برنامه (به‌همراه میانبر سنجاق‌شده به‌عنوان جایگزین برای لانچرهای OEM).
- **همگام‌سازی خودکار وضعیت** بین برنامه و ویجت از طریق `TorchCallback`.
- **پوسته‌های روشن و تاریک** با ذخیره محلی روی دستگاه شما.
- **31 زبان رابط کاربری** با پشتیبانی RTL برای زبان‌های عربی و عبری.
- **حریم خصوصی کامل**: بدون مجوز `INTERNET`، بدون تبلیغات و بدون جمع‌آوری داده.

## دارایی‌ها و مجوز

- آیکون برنامه (`icon.jpg` و فایل‌های PNG مشتق‌شده در `android/app/src/main/res/mipmap-*` و `fastlane/`) اثر اصلی **BusyaProject** است و تحت **The Unlicense** به مالکیت عمومی واگذار شده است.

## پیوندها

- **کد منبع:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **ردیاب مشکلات:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **نسخه‌ها / گزارش تغییرات:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **نویسنده:** BusyaProject (`support@busya.org`)

## ساخت از کد منبع (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

اگر متغیرهای محیطی امضا (`KEYSTORE_FILE`، `KEYSTORE_PASSWORD`، `KEY_ALIAS`، `KEY_PASSWORD`) تنظیم نشده باشند، Gradle یک فایل APK انتشار بدون امضا و مناسب برای F-Droid می‌سازد.

یک اسکریپت جایگزین برای ساخت مستقیم روی دستگاه بدون Gradle نیز موجود است:

```bash
bash scripts/build-apk.sh
```

## مجوز

منتشرشده در مالکیت عمومی تحت [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*

</div>
