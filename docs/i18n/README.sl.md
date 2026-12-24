<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · **🇸🇮 Slovenščina** · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lahka, hitra in zasebnosti zavezana svetilka brez povezave za Android. Brez oglasov, brez sledilcev, brez analitike in brez dovoljenja za internet.

Izdelana v čistem **Android Camera2 + Java** (brez zunanjih odvisnosti) — takojšen zagon in izjemno majhen APK.

## Funkcije

- **Takojšnje upravljanje LED-svetilke** prek domorodnega API-ja Android `Camera2` (`setTorchMode`).
- **Kompakten pripomoček `1×1` za domači zaslon** z vklopom/izklopom z enim dotikom in gumbom *Dodaj pripomoček* v aplikaciji (ter pripeto bližnjico kot rezervo za zaganjalnike OEM).
- **Samodejna sinhronizacija stanja** med aplikacijo in pripomočkom prek `TorchCallback`.
- **Svetla in temna tema**, shranjeni lokalno v napravi.
- **31 jezikov vmesnika** s podporo RTL za arabščino in hebrejščino.
- **Popolna zasebnost**: brez dovoljenja `INTERNET`, brez oglasov, brez zbiranja podatkov.

## Sredstva in licenca

- Ikona aplikacije (`icon.jpg` in iz nje ustvarjene datoteke PNG v `android/app/src/main/res/mipmap-*` ter `fastlane/`) je izvirno delo **BusyaProject**, predano v javno last pod **The Unlicense**.

## Povezave

- **Izvorna koda:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Sledilnik težav:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Izdaje / Dnevnik sprememb:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Avtor:** BusyaProject (`support@busya.org`)

## Gradnja iz izvorne kode (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Kadar okoljske spremenljivke za podpisovanje (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) niso nastavljene, Gradle zgradi nepodpisan release APK, primeren za F-Droid.

Priložen je tudi nadomestni skript za gradnjo neposredno na napravi brez Gradla:

```bash
bash scripts/build-apk.sh
```

## Licenca

Objavljeno v javni lasti pod [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
