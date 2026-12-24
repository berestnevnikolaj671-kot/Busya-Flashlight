<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · **🇮🇹 Italiano** · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Torcia offline leggera, veloce e incentrata sulla privacy per Android. Nessuna pubblicità, nessun tracker, nessuna analitica e nessun permesso di accesso a Internet.

Realizzata in puro **Android Camera2 + Java** (zero dipendenze esterne) — avvio istantaneo e APK minuscolo.

## Funzionalità

- **Controllo istantaneo del LED** tramite l'API nativa Android `Camera2` (`setTorchMode`).
- **Widget compatto `1×1` per la schermata iniziale** con accensione/spegnimento in un tocco e pulsante *Aggiungi widget* nell'app (più scorciatoia fissata come ripiego per i launcher OEM).
- **Sincronizzazione automatica dello stato** tra app e widget tramite `TorchCallback`.
- **Temi chiaro e scuro** salvati localmente sul dispositivo.
- **31 lingue dell'interfaccia** con supporto RTL per arabo ed ebraico.
- **Privacy completa**: nessun permesso `INTERNET`, nessuna pubblicità, nessuna raccolta dati.

## Risorse e Licenza

- L'icona dell'app (`icon.jpg` e i PNG derivati in `android/app/src/main/res/mipmap-*` e `fastlane/`) è opera originale di **BusyaProject**, dedicata al pubblico dominio sotto **The Unlicense**.

## Collegamenti

- **Codice sorgente:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Segnalazione problemi:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Rilasci / Registro modifiche:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autore:** BusyaProject (`support@busya.org`)

## Compilazione dal codice sorgente (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Quando le variabili d'ambiente per la firma (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) non sono impostate, Gradle compila un APK release non firmato adatto a F-Droid.

È incluso anche uno script alternativo di compilazione direttamente sul dispositivo senza Gradle:

```bash
bash scripts/build-apk.sh
```

## Licenza

Rilasciato nel pubblico dominio sotto [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
