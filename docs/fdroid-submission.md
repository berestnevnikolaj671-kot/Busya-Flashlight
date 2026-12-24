# F-Droid submission draft (`metadata/org.busya.flashlight.yml`)

> Copy this file into `metadata/org.busya.flashlight.yml` when opening a Merge Request
> against `https://gitlab.com/fdroid/fdroiddata`. Do NOT commit it to the root of the app repo.

```yaml
Categories:
  - System
License: Unlicense
AuthorName: BusyaProject
AuthorEmail: support@busya.org
SourceCode: https://github.com/berestnevnikolaj671-kot/Busya-Flashlight
IssueTracker: https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/issues
Changelog: https://github.com/berestnevnikolaj671-kot/Busya-Flashlight/releases

AutoName: Busya Flashlight

Builds:
  - versionName: 2.0.1
    versionCode: 3
    commit: v2.0.1
    subdir: android/app
    gradle:
      - yes

AutoUpdateMode: Version
UpdateCheckMode: Tags
UpdateCheckData: android/app/build.gradle.kts|versionCode\s*=\s*(\d+)|.|versionName\s*=\s*"([^"]+)"
CurrentVersion: 2.0.1
CurrentVersionCode: 3
```
