# Panduan AI Agent (Universal)

Repo ini adalah proyek Android/Kotlin berbasis **Massbim Dev Android Template**.

## Aturan Build Inti
- **100% Kotlin & Jetpack Compose Material 3**.
- **JANGAN** tambahkan plugin `org.jetbrains.kotlin.android` — AGP 9.5+ sudah mengaktifkan built-in Kotlin secara default.
- Semua nomor versi dependency dan plugin **wajib** diletakkan di `gradle/libs.versions.toml` (satu-satunya sumber kebenaran, dipantau oleh Dependabot).
- Gunakan convention plugins `massbim.*` dari `build-logic/` untuk modul baru:
  - `massbim.android.application` (sudah termasuk `massbim.detekt` dan perhitungan `versionCode` otomatis)
  - `massbim.android.library`
  - `massbim.android.compose`
  - `massbim.jvm.library`
- **Naik versi rilis:** cukup ubah `VERSION_NAME` (format SemVer `x.y.z` atau `x.y.z-beta.1`) di `gradle.properties`. `versionCode` dihitung otomatis dengan rumus `MAJOR * 10000 + MINOR * 100 + PATCH`.
- **Jangan pernah** menulis keystore, password, atau token ke dalam kode maupun file yang ter-commit.

## Penyesuaian Per Proyek
File ini sengaja dibuat ringan. Saat proyek baru dimulai dari template, sesuaikan bagian arsitektur, nama package, fitur, atau aturan khusus aplikasi langsung di file ini.
