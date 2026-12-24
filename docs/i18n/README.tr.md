<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · **🇹🇷 Türkçe**
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android için hafif, hızlı ve gizlilik odaklı çevrimdışı el feneri. Reklam yok, izleyici yok, analitik yok ve internet izni gerektirmez.

Saf **Android Camera2 + Java** ile geliştirilmiştir (sıfır harici bağımlılık) — anında açılış ve çok küçük APK boyutu.

## Özellikler

- **Anında LED fener kontrolü**: yerel Android `Camera2` API (`setTorchMode`) kullanır.
- **Kompakt `1×1` ana ekran widget'ı**: tek dokunuşla açma/kapama ve uygulama içi *Widget ekle* düğmesi (OEM başlatıcılar için sabitlenmiş kısayol yedek seçeneği ile).
- **Otomatik durum senkronizasyonu**: uygulama ve widget `TorchCallback` üzerinden otomatik eşzamanlanır.
- **Açık ve koyu temalar**: cihazınızda yerel olarak saklanır.
- **31 arayüz dili**: Arapça ve İbranice için RTL desteğiyle.
- **Tam gizlilik**: `INTERNET` izni yok, reklam yok, veri toplama yok.

## Varlıklar ve Lisans

- Uygulama simgesi (`icon.jpg` ve `android/app/src/main/res/mipmap-*` ile `fastlane/` altındaki türetilmiş PNG dosyaları) **BusyaProject**'in özgün çalışmasıdır ve **The Unlicense** kapsamında kamu malına adanmıştır.

## Bağlantılar

- **Kaynak kodu:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Sorun takipçisi:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Sürümler / Değişiklik günlüğü:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Yazar:** BusyaProject (`support@busya.org`)

## Kaynaktan Derleme (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

İmzalama ortam değişkenleri (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) ayarlanmadığında Gradle, F-Droid'e uygun imzasız bir release APK derler.

Gradle olmadan doğrudan cihaz üzerinde derleme yapmak için alternatif bir betik de dahildir:

```bash
bash scripts/build-apk.sh
```

## Lisans

[The Unlicense](../../LICENSE) kapsamında kamu malı olarak yayınlanmıştır.

*By BusyaTM — protect your privacy.*
