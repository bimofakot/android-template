# Panduan Kontribusi

Terima kasih sudah tertarik berkontribusi!

## Alur Kerja
1. Fork repositori atau buat branch baru dari main.
2. Lakukan perubahan dengan gaya penulisan commit Conventional Commits (feat:, fix:, refactor:, docs:, chore:, ci:).
3. Jalankan pemeriksaan kualitas sebelum membuka Pull Request: ./gradlew detekt lint testDebugUnitTest
4. Buka Pull Request ke branch main dan isi checklist pada template PR.

## Penomoran Versi
Cukup ubah VERSION_NAME di gradle.properties (format SemVer x.y.z). versionCode akan dihitung otomatis dengan rumus MAJOR * 10000 + MINOR * 100 + PATCH.
