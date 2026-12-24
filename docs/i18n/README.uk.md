<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · **🇺🇦 Українська** · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Легкий, швидкий і повністю приватний офлайн-ліхтарик для Android. Без реклами, без трекерів, без аналітики й без дозволу на інтернет.

Написаний на чистому **Android Camera2 + Java** без зовнішніх залежностей — миттєвий запуск і мінімальний розмір APK.

## Можливості

- **Миттєве керування світлодіодним спалахом** через нативний Android `Camera2` API (`setTorchMode`).
- **Компактний віджет `1×1` на робочий стіл**: увімкнення/вимкнення в один дотик із кнопкою *«Додати віджет»* у застосунку (та запасним варіантом закріпленого ярлика для OEM-лаунчерів).
- **Автоматична синхронізація стану** між застосунком і віджетом через `TorchCallback`.
- **Світла й темна теми** зі збереженням налаштувань локально на пристрої.
- **31 мова інтерфейсу** з підтримкою RTL для арабської та івриту.
- **Повна приватність**: немає дозволу `INTERNET`, немає реклами, немає збору даних.

## Ресурси та ліцензія

- Іконка застосунку (`icon.jpg` і похідні PNG в `android/app/src/main/res/mipmap-*` та `fastlane/`) — авторська графіка **BusyaProject**, передана в суспільне надбання під ліцензією **The Unlicense**.

## Посилання

- **Вихідний код:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Трекер помилок:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Релізи / історія змін:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Автор:** BusyaProject (`support@busya.org`)

## Збірка з вихідного коду (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Якщо змінні середовища підпису (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) не задані, Gradle збирає непідписаний release APK, придатний для F-Droid.

Також доступний альтернативний скрипт збірки просто на пристрої без Gradle:

```bash
bash scripts/build-apk.sh
```

## Ліцензія

Передано в суспільне надбання під ліцензією [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
