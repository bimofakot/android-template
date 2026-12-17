<div align="center">

# Android Template — Massbim Dev

**Repositori template universal untuk proyek Android & Kotlin (aplikasi maupun library) — modern, modular, siap dipakai di Google AI Studio, dan terotomasi penuh dengan GitHub Actions & Dependabot.**

[![CI](https://img.shields.io/github/actions/workflow/status/bimofakot/android-template/ci.yml?branch=main&style=for-the-badge&label=CI)](https://github.com/bimofakot/android-template/actions/workflows/ci.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![AGP](https://img.shields.io/badge/AGP-9.5.3-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/build)
[![Gradle](https://img.shields.io/badge/Gradle-9.9.4-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)
[![Compose](https://img.shields.io/badge/Compose%20BOM-2026.12.00-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/compose)
[![License](https://img.shields.io/github/license/bimofakot/android-template?style=for-the-badge)](LICENSE)

[Stack & Struktur](#stack--struktur) · [Cara Pakai](#cara-menggunakan-template) · [Otomasi CI/CD](#otomasi-github-actions--dependabot) · [Checklist Repo Baru](#checklist-setting-repositori-github)

</div>

---

## Stack & Struktur

| Komponen | Versi | Catatan |
| :--- | :--- | :--- |
| **Bahasa & UI** | Kotlin `2.5.0` · Compose BOM `2026.12.00` | 100% Kotlin & Jetpack Compose Material 3 |
| **Build System** | Gradle `9.9.4` · AGP `9.5.3` | Built-in Kotlin aktif (tanpa `org.jetbrains.kotlin.android`) |
| **Coroutines** | `1.11.0` | Asynchronous & concurrency standar |
| **SDK & JDK** | `minSdk 26` · `targetSdk 37` · `compileSdk 37.1` | `compileSdkMinor = 1` · JDK `17` |
| **Kualitas Kode** | `dev.detekt` `2.0.0-alpha.8` | `ktlint_official` (`.editorconfig`), *workaround* sementara `NoConsecutiveBlankLines` |
| **Modularisasi** | `build-logic/` + `gradle/libs.versions.toml` | Convention plugins `massbim.*` & satu *source of truth* versi |

### Peta Struktur Proyek

<pre>
android-template/
├── .github/                  # Workflows (CI, Release), Dependabot, Templates, Security
├── app/                      # Modul contoh aplikasi Android (hapus jika repo library)
├── library/                  # Modul contoh library Kotlin/Android (hapus jika repo app)
├── build-logic/              # Convention plugins modular (massbim.*)
├── config/detekt/            # Konfigurasi detekt & ktlint rules
├── gradle/                   # Version catalog (libs.versions.toml) & wrapper
├── AGENTS.md                 # Panduan ringkas untuk Google AI Studio & AI agent lain
└── gradle.properties         # VERSION_NAME (SemVer) & properti build global
</pre>

---

## Cara Menggunakan Template

1. Klik **Use this template → Create a new repository**.
2. Biarkan **Include all branches** dalam posisi **Off** (hanya menyalin branch `main` yang bersih).
3. Clone repositori baru, atau langsung import ke **Google AI Studio**.
4. Sesuaikan modul sesuai jenis proyek:

| Jenis Proyek | Yang Dihapus | Yang Disesuaikan |
| :--- | :--- | :--- |
| **Aplikasi Android** | Folder `library/` dan `include(":library")` di `settings.gradle.kts` | Ubah `applicationId` & `namespace` di `app/build.gradle.kts` |
| **Library** | Folder `app/` dan `include(":app")` di `settings.gradle.kts` | Ganti nama modul `:library` sesuai nama library |

5. **Lisensi:** file `LICENSE` bawaan adalah `Apache-2.0`. Bebas diganti ke `MIT`, `GPL-3.0`, atau dihapus di repo turunan.
6. **Naik Versi:** cukup ubah `VERSION_NAME` di `gradle.properties` (format SemVer `x.y.z`). `versionCode` dihitung otomatis (`MAJOR * 10000 + MINOR * 100 + PATCH`).

> [!IMPORTANT]
> Fitur Template di GitHub **hanya menyalin file dan struktur folder** dengan satu commit awal yang bersih. Seluruh pengaturan di tab **Settings** (*Rulesets*, *Pull Requests*, *Actions permissions*, *Advanced Security*, dan *Secrets*) **tidak ikut terbawa**, sehingga wajib diatur ulang di setiap repo baru melalui checklist di bawah.

---

## Otomasi GitHub Actions & Dependabot

| Workflow | Pemicu | Fungsi Utama |
| :--- | :--- | :--- |
| **`ci.yml`** | `push` & `pull_request` ke `main` | Menjalankan `detekt`, `lint`, `testDebugUnitTest`, dan `compileDebugKotlin` (tanpa secret). |
| **`release.yml`** | `push` ke `main` saat `VERSION_NAME` naik | Auto-detect kenaikan versi tanpa `git tag` manual. Otomatis di-skip pada repo template. Jika secret signing belum ada & `STRICT_RELEASE_SIGNING` bukan `true`, step signing di-skip dengan peringatan kuning. Untuk repo *library-only*, otomatis membuat tag & GitHub Release. |
| **`dependabot.yml`** | Mingguan (Senin `09:00` WIB) | Memperbarui dependency secara berkelompok (`detekt`, `gradle-patch-minor`, `gradle-major`, `github-actions-updates`) dengan *cooldown* 7 hari. |

---

## Checklist Setting Repositori GitHub

<details>
<summary><b>Klik untuk membuka checklist lengkap (6 bagian — wajib di setiap repo baru)</b></summary>

### 1. Khusus Repo Template (`android-template`)
- [ ] `Settings → General`: centang **Template repository**.
- [ ] Jangan simpan secret keystore di repo template.

### 2. General & Pull Requests
- [ ] Aktifkan **Allow squash merging** (matikan *merge commits* & *rebase merging*).
- [ ] Aktifkan **Always suggest updating pull request branches**.
- [ ] Aktifkan **Allow auto-merge** (nyaman untuk PR Dependabot yang lulus CI).
- [ ] Aktifkan **Automatically delete head branches**.

### 3. Rulesets Proteksi Branch & Tag
Buat di `Settings → Rules → Rulesets`:
- [ ] **`protect-main-safety`** (branch, *Active*, target *Include default branch*, bypass list kosong): centang **Restrict deletions** & **Block force pushes**.
- [ ] **`protect-main-pr`** (branch, *Active*, target *Include default branch*; solo dev boleh masukkan *Repository admin* ke bypass list): centang **Require a pull request before merging**, **Dismiss stale pull request approvals**, **Require conversation resolution before merging**, **Require linear history**, dan **Require status checks to pass** (`Build, Lint & Test`).
- [ ] **`protect-release-tags`** (tag, *Active*, pattern `refs/tags/v*`): centang **Restrict deletions**, **Restrict updates**, dan **Block force pushes**.

### 4. Actions Permissions
- [ ] `Settings → Actions → General → Workflow permissions`: pilih **Read repository contents and packages permissions**.
- [ ] `Fork pull request workflows`: pilih **Require approval for first-time contributors**.

### 5. Advanced Security & Code Security
- [ ] Aktifkan **Private vulnerability reporting** (*Require a CWE assignment*: Off, *Daily advisory limit*: `10`).
- [ ] Aktifkan **Dependency graph**, **Dependabot alerts**, **Malware alerts**, **Dependabot security updates**, dan **Grouped security updates**.
- [ ] Aktifkan **Secret Protection** dan **Push protection**.
- [ ] Biarkan **AI Scan** & **Agentic autofix** dalam posisi **Off** agar tidak menguras kredit AI.

### 6. Secrets & Variables (Khusus Repo Aplikasi Turunan)
Tambahkan di `Settings → Secrets and variables → Actions`:
- [ ] **Secrets:** `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.
- [ ] **Variables (opsional):** `STRICT_RELEASE_SIGNING` (`false` saat setup, `true` saat produksi).

</details>

---

<div align="center">

[Panduan Kontribusi](CONTRIBUTING.md) · [Changelog](CHANGELOG.md) · [Kebijakan Keamanan](.github/SECURITY.md) · [Dukungan](.github/SUPPORT.md)

<sub>Dikelola oleh **Massbim Dev** (`bimofakot`)</sub>

</div>
