# Android Template — Massbim Dev

![CI](https://img.shields.io/github/actions/workflow/status/bimofakot/android-template/ci.yml?branch=main&label=CI)
![License](https://img.shields.io/github/license/bimofakot/android-template)

Repositori template universal untuk proyek **Android & Kotlin** (aplikasi maupun library) milik **Massbim Dev (bimofakot)**. Dirancang agar rapi, modern, siap di-import ke **Google AI Studio** atau AI agent lain, dan otomatis terkelola dengan GitHub Actions & Dependabot.

## Stack & Standar (Desember 2026)
- **Bahasa & UI:** 100% Kotlin 2.5.0 & Jetpack Compose Material 3 (BOM 2026.12.00)
- **Build System:** Gradle Wrapper 9.9.4 + AGP 9.5.3 (Built-in Kotlin aktif, tanpa org.jetbrains.kotlin.android)
- **Coroutines:** 1.11.0
- **SDK & JDK:** minSdk 26, targetSdk 37, compileSdk 37.1 (compileSdkMinor = 1), JDK 17
- **Kualitas Kode:** dev.detekt (2.0.0-alpha.8, workaround sementara NoConsecutiveBlankLines) + ktlint_official (.editorconfig)
- **Struktur Modular:** build-logic/ convention plugins (massbim.*) + gradle/libs.versions.toml

## Cara Menggunakan Template
1. Klik **Use this template -> Create a new repository**.
2. Clone repositori baru (atau langsung import ke **Google AI Studio**).
3. Sesuaikan kebutuhan:
   - **Proyek Aplikasi:** hapus folder library/ dan baris include(:library) di settings.gradle.kts, lalu ubah applicationId/namespace di app/build.gradle.kts.
   - **Proyek Library:** hapus folder app/ dan baris include(:app) di settings.gradle.kts, lalu ganti nama modul :library.
4. **Lisensi:** file LICENSE bawaan template adalah Apache-2.0. Kamu bebas menggantinya ke MIT, GPL-3.0, atau menghapusnya sesuai jenis proyek turunan.
5. **Naik Versi:** cukup ubah VERSION_NAME di gradle.properties (format SemVer x.y.z). versionCode otomatis dihitung (MAJOR * 10000 + MINOR * 100 + PATCH).

## Otomasi GitHub Actions & Dependabot
- **ci.yml:** jalan saat push/pull_request ke main (tanpa secret). Menjalankan detekt, lint, testDebugUnitTest, dan compileDebugKotlin.
- **release.yml:** auto-detect kenaikan VERSION_NAME di gradle.properties setiap push ke main (tidak perlu git tag manual).
  - Dilewati otomatis pada repo berstatus template.
  - Jika secret signing belum dipasang dan variable STRICT_RELEASE_SIGNING tidak bernilai true, step signing akan di-skip dengan peringatan kuning dan daftar secret yang kurang di Step Summary.
  - Untuk repo library-only (tanpa folder app/), otomatis membuat tag & GitHub Release.
- **dependabot.yml:** jadwal mingguan (Senin 09:00 WIB), dikelompokkan (detekt, gradle-patch-minor, gradle-major, github-actions-updates), dengan cooldown 7 hari agar PR tetap bersih.

## Checklist Setting Repositori GitHub

### 1. Khusus Repo Template (android-template)
- Settings -> General: centang **Template repository**.
- Jangan simpan secret keystore di repo template.

### 2. General & Pull Requests
- Aktifkan **Allow squash merging** (pertimbangkan matikan merge commits & rebase merging).
- Aktifkan **Always suggest updating pull request branches**.
- Aktifkan **Allow auto-merge** (nyaman untuk PR Dependabot yang lulus CI).
- Aktifkan **Automatically delete head branches**.

### 3. Rulesets Proteksi Branch & Tag
Buat di Settings -> Rules -> Rulesets:
1. **protect-main-safety** (branch, Active, target Include default branch, bypass list kosong): centang Restrict deletions & Block force pushes.
2. **protect-main-pr** (branch, Active, target Include default branch; solo dev boleh masukkan Repository admin ke bypass list): centang Require a pull request before merging, Dismiss stale pull request approvals, Require conversation resolution before merging, Require linear history, dan Require status checks to pass (tambahkan job Build, Lint & Test setelah CI jalan sekali).
3. **protect-release-tags** (tag, Active, pattern refs/tags/v*): centang Restrict deletions, Restrict updates, dan Block force pushes.

### 4. Actions Permissions
- Settings -> Actions -> General -> Workflow permissions: pilih **Read repository contents and packages permissions**.
- Fork pull request workflows: pilih **Require approval for first-time contributors**.

### 5. Code Security & Secrets (di Repo Turunan)
- Aktifkan **Dependency graph**, **Dependabot alerts**, **Dependabot security updates**, dan **Private vulnerability reporting**.
- Tambahkan di Settings -> Secrets and variables -> Actions untuk repo aplikasi:
  - **Secrets:** KEYSTORE_BASE64, KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD.
  - **Variables (opsional):** STRICT_RELEASE_SIGNING (false saat setup, true saat produksi).

