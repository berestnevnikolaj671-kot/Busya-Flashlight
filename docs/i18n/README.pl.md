<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · **🇵🇱 Polski** · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lekka, szybka i stawiająca prywatność na pierwszym miejscu latarka offline dla Androida. Bez reklam, bez trackerów, bez analityki i bez uprawnień do internetu.

Stworzona w czystym **Android Camera2 + Java** (zero zewnętrznych zależności) — natychmiastowe uruchamianie i minimalny rozmiar APK.

## Funkcje

- **Natychmiastowe sterowanie diodą LED** przez natywne API Android `Camera2` (`setTorchMode`).
- **Kompaktowy widżet `1×1` na ekran główny** z przełącznikiem jednym dotknięciem i przyciskiem *Dodaj widżet* w aplikacji (oraz przypiętym skrótem jako rozwiązaniem zapasowym dla launcherów OEM).
- **Automatyczna synchronizacja stanu** między aplikacją a widżetem przez `TorchCallback`.
- **Jasny i ciemny motyw** zapisywany lokalnie na urządzeniu.
- **31 języków interfejsu** z obsługą RTL dla języka arabskiego i hebrajskiego.
- **Pełna prywatność**: brak uprawnienia `INTERNET`, brak reklam, brak zbierania danych.

## Zasoby i licencja

- Ikona aplikacji (`icon.jpg` oraz pochodne pliki PNG w `android/app/src/main/res/mipmap-*` i `fastlane/`) jest autorskim dziełem **BusyaProject**, przekazanym do domeny publicznej na mocy **The Unlicense**.

## Linki

- **Kod źródłowy:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Zgłaszanie problemów:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Wydania / Lista zmian:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autor:** BusyaProject (`support@busya.org`)

## Budowanie ze źródeł (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Gdy zmienne środowiskowe podpisywania (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) nie są ustawione, Gradle buduje niepodpisany pakiet release APK odpowiedni dla F-Droid.

Dołączony jest również alternatywny skrypt budowania bezpośrednio na urządzeniu bez Gradle:

```bash
bash scripts/build-apk.sh
```

## Licencja

Udostępniono w domenie publicznej na licencji [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
