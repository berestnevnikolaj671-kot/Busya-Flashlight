<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · **🇨🇳 简体中文** · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

轻量、快速且注重隐私的 Android 离线手电筒。无广告、无追踪器、无分析统计，也无需联网权限。

采用纯 **Android Camera2 + Java** 开发（零外部依赖）— 秒速启动，APK 体积小巧。

## 功能特性

- **即时 LED 手电筒控制**：直接通过原生 Android `Camera2` API（`setTorchMode`）控制闪光灯。
- **紧凑 `1×1` 桌面小组件**：一键开关，并内置 *添加小组件* 按钮（为 OEM 启动器提供固定快捷方式回退方案）。
- **自动状态同步**：应用与小组件通过 `TorchCallback` 自动同步状态。
- **浅色与深色主题**：设置保存在设备本地。
- **31 种界面语言**：支持阿拉伯语和希伯来语的 RTL 从右到左布局。
- **彻底隐私保护**：无 `INTERNET` 权限、无广告、不收集任何数据。

## 资源与版权

- 应用图标（`icon.jpg` 以及 `android/app/src/main/res/mipmap-*` 和 `fastlane/` 下的衍生 PNG 文件）为 **BusyaProject** 原创作品，依 **The Unlicense** 贡献至公有领域。

## 相关链接

- **源代码：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **问题反馈：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **发布版本 / 更新日志：** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **作者：** BusyaProject (`support@busya.org`)

## 从源码构建 (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

如果未设置签名环境变量（`KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD`），Gradle 将生成适用于 F-Droid 的未签名 release APK。

此外还提供了无需 Gradle 的设备端构建脚本：

```bash
bash scripts/build-apk.sh
```

## 许可证

依据 [The Unlicense](../../LICENSE) 释放至公有领域。

*By BusyaTM — protect your privacy.*
