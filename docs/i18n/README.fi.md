<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · **🇫🇮 Suomi** · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Kevyt, nopea ja yksityisyyttä kunnioittava offline-taskulamppu Androidille. Ei mainoksia, ei seurantaa, ei analytiikkaa eikä internet-käyttöoikeutta.

Rakennettu puhtaalla **Android Camera2 + Java** -koodilla (ei ulkoisia riippuvuuksia) — välitön käynnistys ja erittäin pieni APK-koko.

## Ominaisuudet

- **Välitön LED-taskulampun ohjaus** natiivilla Android `Camera2` API:lla (`setTorchMode`).
- **Kompakti `1×1`-aloitusnäytön widget**, jossa on yhden napautuksen kytkin ja sovelluksen sisäinen *Lisää widget* -painike (sekä pikakuvake-vararatkaisu OEM-käynnistimiä varten).
- **Automaattinen tilan synkronointi** sovelluksen ja widgetin välillä `TorchCallback`-rajapinnan kautta.
- **Vaalea ja tumma teema**, jotka tallennetaan paikallisesti laitteeseen.
- **31 käyttöliittymäkieltä** mukaan lukien RTL-tuki arabialle ja heprealle.
- **Täydellinen yksityisyys**: ei `INTERNET`-lupaa, ei mainoksia, ei tiedonkeruuta.

## Resurssit ja lisenssi

- Sovelluksen kuvake (`icon.jpg` ja siitä johdetut PNG-kuvat hakemistoissa `android/app/src/main/res/mipmap-*` ja `fastlane/`) on **BusyaProjectin** alkuperäisteos, joka on luovutettu julkiseen käyttöön **The Unlicense** -ehdoilla.

## Linkit

- **Lähdekoodi:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Ongelmanseuranta:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Julkaisut / muutosloki:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Tekijä:** BusyaProject (`support@busya.org`)

## Kääntäminen lähdekoodista (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Kun allekirjoituksen ympäristömuuttujia (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) ei ole asetettu, Gradle rakentaa allekirjoittamattoman F-Droidille sopivan release-APK:n.

Mukana on myös vaihtoehtoinen skripti kääntämiseen suoraan laitteella ilman Gradlea:

```bash
bash scripts/build-apk.sh
```

## Lisenssi

Julkaistu julkiseen käyttöön lisenssillä [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
