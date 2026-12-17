# Panduan AI Agent (Universal)

Repo ini adalah proyek Android/Kotlin berbasis **Massbim Dev Android Template**.

## Aturan Build Inti
- **100% Kotlin & Jetpack Compose Material 3**.
- **JANGAN** tambahkan plugin org.jetbrains.kotlin.android - AGP 9.5+ sudah mengaktifkan built-in Kotlin secara default.
- Semua nomor versi dependency dan plugin **wajib** diletakkan di gradle/libs.versions.toml (satu-satunya sumber kebenaran, dipantau oleh Dependabot).
- Gunakan **compileSdk 37** dengan **compileSdkMinor = 1** (37.1) agar kompatibel dengan Compose BOM 2026.12.00.
- Gunakan convention plugins massbim.* dari build-logic/ untuk modul baru:
  - massbim.android.application (sudah termasuk massbim.detekt dan perhitungan versionCode otomatis)
  - massbim.android.library
  - massbim.android.compose
  - massbim.jvm.library
- **Naik versi rilis:** cukup ubah VERSION_NAME (format SemVer x.y.z atau x.y.z-beta.1) di gradle.properties. versionCode dihitung otomatis dengan rumus MAJOR * 10000 + MINOR * 100 + PATCH.
- **Keystore:** biarkan build debug memakai debug.keystore bawaan Android SDK/runner. **Jangan pernah** membuat atau meng-commit file .jks, .keystore, password, maupun token ke dalam repositori.

## Penyesuaian Per Proyek
File ini sengaja dibuat ringan. Saat proyek baru dimulai dari template, sesuaikan bagian arsitektur, nama package, fitur, atau aturan khusus aplikasi langsung di file ini.
