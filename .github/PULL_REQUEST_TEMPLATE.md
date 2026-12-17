## Ringkasan Perubahan
- 

## Jenis Perubahan
- [ ] `feat`: Fitur baru
- [ ] `fix`: Perbaikan bug
- [ ] `refactor`: Perapian kode tanpa mengubah perilaku
- [ ] `docs`: Dokumentasi
- [ ] `chore` / `ci`: Build, dependency, atau workflow

## Checklist
- [ ] Kode mengikuti aturan `detekt` / `ktlint_official`.
- [ ] `./gradlew detekt lint testDebugUnitTest` lulus di lokal.
- [ ] Tidak ada secret, keystore, atau file sensitif yang ikut ter-commit.
- [ ] Jika rilis versi baru: `VERSION_NAME` di `gradle.properties` sudah diperbarui.
