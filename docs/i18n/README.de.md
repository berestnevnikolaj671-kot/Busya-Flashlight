<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · **🇩🇪 Deutsch** · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Leichte, schnelle und datenschutzfreundliche Offline-Taschenlampe für Android. Keine Werbung, keine Tracker, keine Analytik und keine Internetberechtigung.

Entwickelt mit reinem **Android Camera2 + Java** (ohne externe Abhängigkeiten) — sofortiger Start und winzige APK-Größe.

## Funktionen

- **Sofortige LED-Taschenlampensteuerung** über die native Android-`Camera2`-API (`setTorchMode`).
- **Kompaktes `1×1`-Startbildschirm-Widget** zum Umschalten per Fingertipp samt In-App-Schaltfläche *Widget hinzufügen* (sowie Verknüpfungs-Fallback für OEM-Launcher).
- **Automatische Zustandssynchronisierung** zwischen App und Widget über `TorchCallback`.
- **Helles und dunkles Design**, lokal auf dem Gerät gespeichert.
- **31 Oberflächensprachen** inklusive RTL-Unterstützung für Arabisch und Hebräisch.
- **Vollständige Privatsphäre**: keine `INTERNET`-Berechtigung, keine Werbung, keine Datenerhebung.

## Grafiken & Lizenz

- Das App-Symbol (`icon.jpg` sowie die abgeleiteten PNG-Dateien unter `android/app/src/main/res/mipmap-*` und `fastlane/`) ist ein Originalwerk von **BusyaProject** und unter **The Unlicense** gemeinfrei freigegeben.

## Links

- **Quellcode:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Fehlerverfolgung:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Releases / Änderungsprotokoll:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autor:** BusyaProject (`support@busya.org`)

## Aus dem Quellcode erstellen (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Wenn keine Signierungs-Umgebungsvariablen (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) gesetzt sind, erstellt Gradle eine unsignierte Release-APK für F-Droid.

Alternativ liegt ein Build-Skript für das direkte Erstellen auf dem Gerät ohne Gradle bei:

```bash
bash scripts/build-apk.sh
```

## Lizenz

Unter [The Unlicense](../../LICENSE) in die Gemeinfreiheit entlassen.

*By BusyaTM — protect your privacy.*
