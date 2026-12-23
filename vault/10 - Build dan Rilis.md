# Build dan Rilis

## Versi dan Android config pada source yang diaudit

`gradle.properties` menyetel `appVersion=2.1.3`; `androidApp/build.gradle.kts` menyetel application ID `com.versa.music`, versionCode 6, minSdk 24, targetSdk 37, dan compile SDK Android 37 minor 1. Debug menambah `.debug`; benchmark menambah `.benchmark`; variant `izzy` mematikan updater. Jangan bump versi kecuali owner menyatakan release berikutnya siap.

Gradle wrapper dipatok di `gradle/wrapper/gradle-wrapper.properties` ke Gradle 9.8.2. README dan panduan mesin owner menyebut JDK 21 sebagai runtime Gradle. Build script meminta Java toolchain 25 pada beberapa bagian, sementara Android compileOptions adalah Java 21. Artinya runtime Gradle dan compiler toolchain adalah hal berbeda; pastikan toolchain 25 dapat ditemukan (Foojay resolver terpasang) sebelum build. Jangan menyimpulkan bahwa JDK 21 runtime saja selalu cukup.

SDK path berada di `local.properties`/environment lokal dan tidak portable. Android target rilis saja. Ada build script untuk target lain, tapi project owner tidak memelihara desktop/iOS sebagai Versa.

## Debug build

Di PowerShell, dari root repo:

```powershell
.\gradlew.bat :androidApp:assembleDebug --console=plain --no-parallel --max-workers=1
```

Debug output: `androidApp/build/outputs/apk/debug/androidApp-debug.apk`. Jika machine owner memakai Gradle manual, ia memiliki instruksi/path di `AGENTS.md`; utamakan wrapper/pin repo jika sesuai environment. Build dapat lambat dan RAM terbatas.

## Release signing

Task release: `:androidApp:assembleRelease`. Release R8-minified dan resource-shrunk. Signing membaca env `KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`, atau ignored `keystore.properties`. Jangan membuka/menyalin nilainya, commit file tersebut, mengubah key, atau membuat klaim APK release signed tanpa memeriksa signature hasil.

## Publikasi

1. Owner menyatakan release siap; baru kemudian bump `appVersion` dan versionCode.
2. Catat hanya perubahan yang benar-benar masuk build di `docs/release/vX.Y.Z/NOTES.md`.
3. Build Android serial; jangan edit source saat build. Simpan bukti exit code/log dan artifact baru.
4. Verifikasi package/version/signature dan artifact yang akan dipublikasikan.
5. Buat GitHub Release tag `vX.Y.Z`, latest dan bukan prerelease; asset bernama `Versa-X.Y.Z.apk` (tanpa `v`) dan link notes cocok.
6. Updater membandingkan GitHub tag dengan versionName dan mencari APK asset di repo `rendiataya/Versa`.

## Git dan batasan task

Branch kerja owner `versa-release`; commit factual subject dalam English; push `git push origin versa-release:main`. Author mengikuti Git config owner, tanpa AI co-author. Cek `git status` sebelum stage; jangan stage `.obsidian/`, `local.properties`, keystore, output build, atau perubahan lain di luar task. Lihat [[16 - Handoff AI]] dan [[13 - Riwayat Rilis]].
