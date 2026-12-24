<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · **🇰🇵 조선말** · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android용 가볍고 빠르며 사생활보호를 최우선으로 하는 오프라인 손전지입니다. 광고, 추적기, 분석도구, 인터네트 권한이 없습니다.

순수 **Android Camera2 + Java**로 개발되여 (외부 의존성 없음) 즉각 기동하며 APK 크기가 매우 작습니다.

## 기능

- **즉각적인 LED 손전지 제어**: 본래의 Android `Camera2` API(`setTorchMode`)를 직접 리용합니다.
- **간결한 `1×1` 첫 화면 위제트**: 한 번 누르기로 켜고 끄며 응용프로그람 안의 *위제트 추가* 단추를 지원합니다(OEM 기동기용 고정 단축키 예비방안 포함).
- **자동 상태 동기화**: `TorchCallback`을 통해 응용프로그람과 위제트 상태를 자동으로 맞춥니다.
- **밝은 주제와 어두운 주제**: 장치 본기에 보관됩니다.
- **31개 대면부 언어**: 아랍어와 히브리어의 RTL 배치를 지원합니다.
- **완전한 사생활보호**: `INTERNET` 권한 없음, 광고 없음, 자료수집 없음.

## 자원과 사용허가

- 응용프로그람 상징(`icon.jpg` 및 `android/app/src/main/res/mipmap-*`, `fastlane/` 아래의 파생 PNG 화일들)은 **BusyaProject**의 원작이며 **The Unlicense**에 따라 공공령역으로 공개되였습니다.

## 련결

- **원시코드:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **문제추적기:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **발표판 / 변경리력:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **작성자:** BusyaProject (`support@busya.org`)

## 원시코드에서 구축하기 (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

수표환경변수(`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`)가 설정되여 있지 않으면 Gradle은 F-Droid에 적합한 미수표 release APK를 생성합니다.

Gradle 없이 장치에서 직접 구축하는 대체 각본도 포함되여 있습니다:

```bash
bash scripts/build-apk.sh
```

## 사용허가

[The Unlicense](../../LICENSE)에 따라 공공령역에 공개되였습니다.

*By BusyaTM — protect your privacy.*
