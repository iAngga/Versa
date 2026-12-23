# Build, Variant, dan Release — Detail

## Versi/Android target saat ini dari source

`gradle.properties`: `appVersion=2.1.3`. `androidApp/build.gradle.kts`: `applicationId=com.versa.music`, `versionCode=6`, `minSdk=24`, `targetSdk=37`, compile SDK Android 37 minor 1. `debug` menambah suffix `.debug`; `benchmark` suffix `.benchmark`; `izzy` variant mematikan updater. Versi ini adalah nilai checkout sekarang, bukan izin untuk bump.

Kotlin/Gradle project memakai version catalog `gradle/libs.versions.toml`, Kotlin MPP/Compose, Room/KSP dan sejumlah native/platform dependencies. Java toolchain 25 muncul di build scripts, tetapi Android compile sourceCompatibility/targetCompatibility 21. Mesin harus memiliki JDK/toolchain yang sesuai; root AGENTS build example mungkin tidak sinkron. Jangan membocorkan path lokal.

## Build policy

Owner guide: Android release/debug build serial dan resource-heavy; build hanya setelah diminta. Gunakan wrapper/Gradle yang repo/mesin tetapkan, satu worker jika sesuai instruksi proyek. Hindari parallel build. Jangan edit source selama build. Check output baru berdasarkan timestamp/log/task exit, bukan sekadar APK lama.

Debug path: `androidApp/build/outputs/apk/debug/androidApp-debug.apk`. Release build minify/shrink resource; release keystore dari env (`KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) atau ignored `keystore.properties`. Jangan membaca atau menampilkan nilai. Build tanpa signing config bisa menghasilkan unsigned output; jangan upload sebagai rilis.

## Release steps

1. Persetujuan owner untuk next release/version bump.
2. Update `appVersion`/versionCode dan release notes dengan scope yang benar.
3. Build Android release sesuai environment.
4. Verifikasi package, versionName/versionCode, signature, APK size and installability as applicable.
5. Buat tag GitHub `vX.Y.Z`, latest, bukan prerelease; asset `Versa-X.Y.Z.apk`; tautan notes sama.
6. Pastikan updater dapat menemukan asset (repo `rendiataya/Versa`, tag dibandingkan versionName).
7. Commit/push sesuai alur owner dan catat bukti validasi tanpa mengklaim device test yang tidak dilakukan.

## Source control

Kerja di `versa-release`, commit ringkas factual English, author dari git config owner, push `git push origin versa-release:main`. Pastikan `git status` sebelum staging. Jangan stage local `.obsidian`, `local.properties`, ignored keystore, build output, atau perubahan lain yang bukan task.
