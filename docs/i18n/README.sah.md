<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · **🇷🇺 Саха тыла** · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android-ка анаммыт чэпчэки, түргэн уонна толору кистэлэҥ оффлайн фонарь. Рекламата суох, трекера суох, аналитиката суох уонна интэриниэт көҥүлэ суох.

Тас тутулуга суох ыраас **Android Camera2 + Java** тылынан суруллубут — тута үлэлиир уонна APK кээмэйэ олус кыра.

## Кыахтара

- **LED фонары тута салайыы**: нативнай Android `Camera2` API (`setTorchMode`) нөҥүө.
- **Үлэ остуолугар компактнай `1×1` виджет**: биир таарыйыынан холбооһун/араарыы уонна сыһыарыы иһигэр *«Виджет эбии»* кунуопка (OEM-лаунчердарга ярлык резервтаах).
- **Туругу аптамаатынан синхроннааһын**: сыһыарыы уонна виджет `TorchCallback` нөҥүө тэҥнэһэллэр.
- **Сырдык уонна хараҥа тиэмэлэр**: туруоруулар тэрилгэ локально харыстаналлар.
- **Интерфейс 31 тыла**: араб уонна иврит тылларыгар RTL өйөбүллээх.
- **Толору кистэлэҥ**: `INTERNET` көҥүлэ суох, реклама суох, дааннайдар хомуллубаттар.

## Ресурстар уонна лицензия

- Сыһыарыы иконката (`icon.jpg` уонна `android/app/src/main/res/mipmap-*`, `fastlane/` иһигэр баар PNG-файаллар) — **BusyaProject** ааптарскай графиката, **The Unlicense** быһыытынан уопсай бас билиигэ бэриллибит.

## Сигэлэр

- **Исходнай код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Алҕастар трекера:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Тахсыылар / уларыйыылар:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Ааптар:** BusyaProject (`support@busya.org`)

## Исходнай кодтан хомуйуу (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Илии баттааһын переменнайдара (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) ыйыллыбатах буоллахтарына, Gradle F-Droid-ка сөптөөх илии баттамматах release APK хомуйар.

Gradle-та суох тэрилгэ бэйэтигэр хомуйар альтернативнай скрипт эмиэ баар:

```bash
bash scripts/build-apk.sh
```

## Лицензия

[The Unlicense](../../LICENSE) лицензия быһыытынан уопсай бас билиигэ таһаарыллыбыт.

*By BusyaTM — protect your privacy.*
