<!-- busya-lang-switcher:start -->
[🏠 README](../../README.md) | [🇷🇺 Русский](README.ru.md) · [🇬🇧 English](README.en.md) · [🇹🇼 繁體中文](README.zh-Hant.md) · [🇨🇳 简体中文](README.zh-Hans.md) · [🇸🇦 العربية](README.ar.md) · [🇧🇾 Беларуская](README.be.md) · [🇩🇪 Deutsch](README.de.md) · [🇫🇮 Suomi](README.fi.md) · **🇵🇹 Português** · [🇪🇸 Español](README.es.md) · [🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg](README.cy.md) · [🇺🇦 Українська](README.uk.md) · [🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig](README.gd.md) · [🇫🇴 Føroyskt](README.fo.md) · [🇲🇰 Македонски](README.mk.md) · [🇷🇺 Татарча](README.tt.md) · [🇷🇺 Башҡортса](README.ba.md) · [🇷🇺 Саха тыла](README.sah.md) · [🇰🇿 Қазақша](README.kk.md) · [🇦🇿 Azərbaycanca](README.az.md) · [🇲🇳 Монгол](README.mn.md) · [🇮🇪 Gaeilge](README.ga.md) · [🇪🇬 مصري](README.ar-EG.md) · [🇮🇹 Italiano](README.it.md) · [🇮🇷 فارسی](README.fa.md) · [🇰🇵 조선말](README.ko-KP.md) · [🇰🇷 한국어](README.ko-KR.md) · [🇯🇵 日本語](README.ja.md) · [🇸🇪 Svenska](README.sv.md) · [🇵🇱 Polski](README.pl.md) · [🇸🇮 Slovenščina](README.sl.md) · [🇷🇸 Српски](README.sr.md) · [🇸🇰 Slovenčina](README.sk.md) · [🇹🇷 Türkçe](README.tr.md)
<!-- busya-lang-switcher:end -->

---

# Busya™ Flashlight

Lanterna offline leve, rápida e focada na privacidade para Android. Sem anúncios, sem rastreadores, sem analítica e sem permissão de internet.

Desenvolvida com **Android Camera2 + Java** puros (zero dependências externas) — arranque instantâneo e tamanho de APK minúsculo.

## Funcionalidades

- **Controlo instantâneo do LED** através da API nativa Android `Camera2` (`setTorchMode`).
- **Widget compacto `1×1` para o ecrã inicial** com alternância num toque e botão *Adicionar widget* na aplicação (mais alternativa de atalho fixado para launchers OEM).
- **Sincronização automática de estado** entre a aplicação e o widget através de `TorchCallback`.
- **Temas claro e escuro** guardados localmente no dispositivo.
- **31 idiomas de interface** com suporte RTL para árabe e hebraico.
- **Privacidade total**: sem permissão `INTERNET`, sem anúncios e sem recolha de dados.

## Recursos e Licença

- O ícone da aplicação (`icon.jpg` e os PNG derivados em `android/app/src/main/res/mipmap-*` e `fastlane/`) é arte original da **BusyaProject**, dedicada ao domínio público sob **The Unlicense**.

## Ligações

- **Código fonte:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
- **Relatório de problemas:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
- **Lançamentos / Registo de alterações:** https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases
- **Autor:** BusyaProject (`support@busya.org`)

## Compilar a partir do código fonte (Gradle)

```bash
cd android
./gradlew clean :app:assembleRelease
```

Quando as variáveis de ambiente de assinatura (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) não estão definidas, o Gradle gera um APK de lançamento não assinado adequado para o F-Droid.

Também está incluído um script alternativo de compilação diretamente no dispositivo sem Gradle:

```bash
bash scripts/build-apk.sh
```

## Licença

Libertado para o domínio público sob [The Unlicense](../../LICENSE).

*By BusyaTM — protect your privacy.*
