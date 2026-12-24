<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · **🇧🇾 Беларуская** · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Лёгкі, імгненны і цалкам прыватны ліхтарык для Android без рэкламы, трэкераў, аналітыкі і дазволу на інтэрнэт.

Напісаны на чыстым **Android Camera2 + Java** (без знешніх залежнасцяў) — імгненны запуск і мінімальны памер APK.

## Магчымасці

- **Імгненнае кіраванне святлодыёдным ліхтарыкам** праз натыўны Android `Camera2` API (`setTorchMode`).
- **Кампактны віджэт `1×1` на галоўны экран**: уключэнне/выключэнне ў адзін дотык з кнопкай *«Дадаць віджэт»* у дадатку (і запасным варыянтам замацаванага ярлыка для OEM-лаўнчараў).
- **Аўтаматычная сінхранізацыя стану** паміж дадаткам і віджэтам праз `TorchCallback`.
- **Светлая і цёмная тэмы** з захаваннем лакальна на прыладзе.
- **31 мова інтэрфейсу** з падтрымкай RTL для арабскай і іўрыту.
- **Поўная прыватнасць**: няма дазволу `INTERNET`, няма рэкламы, няма збору даных.

## Рэсурсы і ліцэнзія

- Іконка дадатку (`icon.jpg` і вытворныя PNG у `android/app/src/main/res/mipmap-*` і `fastlane/`) — аўтарская праца **BusyaProject**, перададзеная ў грамадскі набытак па ліцэнзіі **The Unlicense**.

## Спасылкі

- **Зыходны код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Трэкер памылак:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Рэлізы / гісторыя змен:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Аўтар:** BusyaProject (`support@busya.org`)

## Зборка з зыходнікаў (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Калі зменныя асяроддзя для подпісу (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) не зададзены, Gradle збірае непадпісаны release APK, прыдатны для F-Droid.

Таксама ёсць альтэрнатыўны скрыпт зборкі на прыладзе без Gradle:

```bash
bash scripts/build-apk.sh
```

## Ліцэнзія

Перададзена ў грамадскі набытак па ліцэнзіі [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
