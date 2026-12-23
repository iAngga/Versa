# Build dan Rilis

Repo `C:\dev\versa`; gunakan JDK 21, Android SDK lokal, Gradle 9.8.2 sesuai setup mesin. Task debug `:androidApp:assembleDebug`, release `:androidApp:assembleRelease`. Pakai `--no-parallel --max-workers=1` dan strategi Kotlin in-process. Debug APK: `androidApp/build/outputs/apk/debug/androidApp-debug.apk`. Release signing dari `keystore.properties`/environment; rahasia jangan commit.

Bump versi hanya saat owner menyatakan rilis siap. Build Android serial, dapat memakan 15–40 menit/~7GB RAM; jangan edit source saat build berjalan. Verifikasi package, versi, signature dan APK. Buat GitHub Release `vX.Y.Z`, latest dan bukan prerelease; asset `Versa-X.Y.Z.apk` tanpa v. Updater membaca repo `rendiataya/Versa`.

Alur Git owner: branch `versa-release`, commit factual Inggris, push `versa-release:main`, author konfigurasi owner. Jangan tambah AI co-author. Lihat [[13 - Riwayat Rilis]].
