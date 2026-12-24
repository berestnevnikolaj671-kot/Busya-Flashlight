<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · [🇵🇹 Português](README.pt.md) · **🇪🇸 Español** · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Linterna sin conexión ligera, rápida y centrada en la privacidad para Android. Sin anuncios, sin rastreadores, sin analítica y sin permiso de internet.

Construida con **Android Camera2 + Java** puro (cero dependencias externas) — arranque instantáneo y un APK diminuto.

## Características

- **Control instantáneo de la linterna LED** mediante la API nativa Android `Camera2` (`setTorchMode`).
- **Widget compacto `1×1` para la pantalla de inicio** con interruptor de un toque y botón *Añadir widget* en la aplicación (además de un acceso directo fijado como alternativa para lanzadores OEM).
- **Sincronización automática del estado** entre la aplicación y el widget mediante `TorchCallback`.
- **Temas claro y oscuro** guardados localmente en tu dispositivo.
- **31 idiomas de interfaz** con soporte RTL para árabe y hebreo.
- **Privacidad total**: sin permiso `INTERNET`, sin anuncios, sin recopilación de datos.

## Recursos y licencia

- El icono de la aplicación (`icon.jpg` y los PNG derivados en `android/app/src/main/res/mipmap-*` y `fastlane/`) es obra original de **BusyaProject**, dedicada al dominio público bajo **The Unlicense**.

## Enlaces

- **Código fuente:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Seguimiento de problemas:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Versiones / Registro de cambios:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autor:** BusyaProject (`support@busya.org`)

## Compilar desde el código fuente (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Cuando no se definen las variables de entorno de firma (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`), Gradle compila un APK de lanzamiento sin firmar apto para F-Droid.

También se incluye un script alternativo de compilación en el propio dispositivo sin Gradle:

```bash
bash scripts/build-apk.sh
```

## Licencia

Publicado en el dominio público bajo [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
