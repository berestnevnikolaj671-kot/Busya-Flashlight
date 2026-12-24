<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · **🇯🇵 日本語** · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Android 向けの軽量・高速・プライバシー重視のオフライン懐中電灯アプリです。広告・トラッカー・解析ツール・インターネット権限は一切ありません。

外部ライブラリなしの純粋な **Android Camera2 + Java** で構築されており、瞬時に起動し APK サイズも極めて小さく抑えられています。

## 主な機能

- **LED ライトを瞬時に制御**：ネイティブの Android `Camera2` API（`setTorchMode`）を直接使用。
- **コンパクトな `1×1` ホーム画面ウィジェット**：ワンタップで点灯／消灯でき、アプリ内の *ウィジェットを追加* ボタンにも対応（OEM ランチャー向けの固定ショートカット代替機能付き）。
- **自動状態同期**：`TorchCallback` によりアプリとウィジェットの状態を自動同期。
- **ライト／ダークテーマ**：設定はデバイス内にローカル保存。
- **31 言語のインターフェース**：アラビア語・ヘブライ語の RTL レイアウト対応。
- **完全なプライバシー**：`INTERNET` 権限なし、広告なし、データ収集なし。

## アセットとライセンス

- アプリアイコン（`icon.jpg` および `android/app/src/main/res/mipmap-*`、`fastlane/` 配下の派生 PNG 画像）は **BusyaProject** のオリジナル作品であり、**The Unlicense** に基づきパブリックドメインに提供されています。

## リンク

- **ソースコード:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **課題トラッカー:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **リリース／変更履歴:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **作者:** BusyaProject (`support@busya.org`)

## ソースからビルド (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

署名用の環境変数（`KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD`）が未設定の場合、Gradle は F-Droid 向けの未署名 release APK を生成します。

Gradle なしで端末上から直接ビルドする代替スクリプトも同梱されています：

```bash
bash scripts/build-apk.sh
```

## ライセンス

[The Unlicense](../../LICENSE) に基づきパブリックドメインに公開されています。

*By BusyaTM — protect your privacy.*
