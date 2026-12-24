<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · **🇦🇿 Azərbaycanca** · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android üçün yüngül, sürətli və məxfilik yönümlü oflayn fənər. Reklam yoxdur, izləyici yoxdur, analitika yoxdur və internet icazəsi tələb etmir.

Təmiz **Android Camera2 + Java** ilə yazılıb (xarici asılılıq yoxdur) — ani işə düşmə və kiçik APK ölçüsü.

## Xüsusiyyətlər

- **Ani LED fənər idarəetməsi**: yerli Android `Camera2` API (`setTorchMode`) ilə.
- **Yığcam `1×1` əsas ekran vidceti**: bir toxunuşla yandırıb-söndürmə və tətbiqdaxili *Vidcet əlavə et* düyməsi (OEM başlatıcılar üçün bərkidilmiş qısayol ehtiyatı ilə).
- **Avtomatik vəziyyət sinxronizasiyası**: tətbiq və vidcet `TorchCallback` vasitəsilə sinxronlaşır.
- **Açıq və tünd mövzular**: cihazınızda yerli olaraq saxlanılır.
- **31 interfeys dili**: ərəb və ivrit dilləri üçün RTL dəstəyi ilə.
- **Tam məxfilik**: `INTERNET` icazəsi yoxdur, reklam yoxdur, məlumat toplanmır.

## Resurslar və Lisenziya

- Tətbiq ikonu (`icon.jpg` və `android/app/src/main/res/mipmap-*` ilə `fastlane/` altındakı PNG faylları) **BusyaProject**-in orijinal işidir və **The Unlicense** altında ictimai mülkiyyətə verilib.

## Keçidlər

- **Mənbə kodu:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Problem izləyicisi:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Buraxılışlar / Dəyişikliklər jurnalı:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Müəllif:** BusyaProject (`support@busya.org`)

## Mənbədən yığma (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

İmzalama mühit dəyişənləri (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) təyin edilmədikdə, Gradle F-Droid üçün uyğun imzalanmamış release APK yaradır.

Gradle olmadan birbaşa cihazda yığmaq üçün alternativ skript də daxil edilib:

```bash
bash scripts/build-apk.sh
```

## Lisenziya

[The Unlicense](../../LICENSE) altında ictimai mülkiyyətə buraxılıb.

*By BusyaTM — protect your privacy.*
