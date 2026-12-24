<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · **🇰🇷 한국어** · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android용 가볍고 빠르며 개인정보 보호를 최우선으로 하는 오프라인 손전등입니다. 광고, 추적기, 분석 도구, 인터넷 권한이 없습니다.

순수 **Android Camera2 + Java**로 제작되어(외부 의존성 없음) 즉시 실행되며 APK 용량이 매우 작습니다.

## 기능

- **즉각적인 LED 손전등 제어**: 네이티브 Android `Camera2` API(`setTorchMode`)를 사용합니다.
- **컴팩트한 `1×1` 홈 화면 위젯**: 한 번의 탭으로 켜고 끄며 앱 내 *위젯 추가* 버튼(OEM 런처용 고정 바로가기 대체 방식 포함)을 제공합니다.
- **자동 상태 동기화**: `TorchCallback`을 통해 앱과 위젯 상태를 자동으로 동기화합니다.
- **라이트 및 다크 테마**: 기기에 로컬로 저장됩니다.
- **31개 인터페이스 언어**: 아랍어 및 히브리어의 RTL 레이아웃을 지원합니다.
- **완벽한 개인정보 보호**: `INTERNET` 권한 없음, 광고 없음, 데이터 수집 없음.

## 에셋 및 라이선스

- 앱 아이콘(`icon.jpg` 및 `android/app/src/main/res/mipmap-*`, `fastlane/` 아래의 파생 PNG 파일)은 **BusyaProject**의 오리지널 아트워크이며 **The Unlicense**에 따라 퍼블릭 도메인으로 공개되었습니다.

## 링크

- **소스 코드:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **이슈 트래커:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **릴리스 / 변경 로그:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **작성자:** BusyaProject (`support@busya.org`)

## 소스에서 빌드 (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

서명 환경 변수(`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`)가 설정되지 않은 경우, Gradle은 F-Droid에 적합한 서명되지 않은 release APK를 빌드합니다.

Gradle 없이 기기에서 직접 빌드하는 대체 스크립트도 포함되어 있습니다:

```bash
bash scripts/build-apk.sh
```

## 라이선스

[The Unlicense](../../LICENSE)에 따라 퍼블릭 도메인으로 배포됩니다.

*By BusyaTM — protect your privacy.*
