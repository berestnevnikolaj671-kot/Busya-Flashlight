<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · **🇹🇼 繁體中文** · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

輕量、快速且注重隱私的 Android 離線手電筒。無廣告、無追蹤器、無分析統計，也不需要網路權限。

以純 **Android Camera2 + Java** 打造（零外部相依套件）— 啟動瞬間完成，APK 體積極小。

## 功能特色

- **即時 LED 手電筒控制**：直接透過原生 Android `Camera2` API（`setTorchMode`）操作閃光燈。
- **精巧 `1×1` 主畫面小工具**：輕點一下即可開關，並內建 *新增小工具* 按鈕（針對 OEM 啟動器提供釘選捷徑備援方案）。
- **自動狀態同步**：應用程式與小工具透過 `TorchCallback` 即時保持同步。
- **淺色與深色主題**：設定保存在裝置本機。
- **31 種介面語言**：支援阿拉伯文與希伯來文的 RTL 由右至左排版。
- **完全隱私**：無 `INTERNET` 權限、無廣告、不收集任何資料。

## 資源與授權

- 應用程式圖示（`icon.jpg` 以及 `android/app/src/main/res/mipmap-*` 與 `fastlane/` 下的衍生 PNG 檔案）為 **BusyaProject** 原創作品，依 **The Unlicense** 釋出至公有領域。

## 相關連結

- **原始碼：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **問題追蹤：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **版本發布／更新日誌：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **作者：** BusyaProject (`support@busya.org`)

## 從原始碼建置 (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

若未設定簽章環境變數（`KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD`），Gradle 會建置未簽章的 release APK，適合 F-Droid 使用。

另外也提供無需 Gradle 的裝置端建置腳本：

```bash
bash scripts/build-apk.sh
```

## 授權條款

依 [The Unlicense](../../LICENSE) 釋出至公有領域。

*By BusyaTM — protect your privacy.*
