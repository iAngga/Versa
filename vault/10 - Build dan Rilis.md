# Build dan Rilis

Repo `C:\dev\versa`; gunakan JDK 21, Android SDK lokal, Gradle 9.8.2 sesuai setup mesin. Task debug `:androidApp:assembleDebug`, release `:androidApp:assembleRelease`. Pakai `--no-parallel --max-workers=1` dan strategi Kotlin in-process. Debug APK: `androidApp/build/outputs/apk/debug/androidApp-debug.apk`. Release signing dari `keystore.properties`/environment; rahasia jangan commit.

Bump versi hanya saat owner menyatakan rilis siap. Build Android serial, dapat memakan 15–40 menit/~7GB RAM; jangan edit source saat build berjalan. Verifikasi package, versi, signature dan APK. Buat GitHub Release `vX.Y.Z`, latest dan bukan prerelease; asset `Versa-X.Y.Z.apk` tanpa v. Updater membaca repo `rendiataya/Versa`.

Alur Git owner: branch `versa-release`, commit factual Inggris, push `versa-release:main`, author konfigurasi owner. Jangan tambah AI co-author. Lihat [[13 - Riwayat Rilis]].

## Langkah build terinci

1. Pastikan branch dan working tree benar; jangan membangun di tengah edit atau ketika build lain berjalan.
2. Pastikan JDK/SDK yang ditunjuk environment dapat diakses. `local.properties` berisi path mesin lokal dan tidak untuk dibagikan.
3. Jalankan task Android saja dengan satu worker agar konsumsi RAM terkendali.
4. Perhatikan exit code Gradle dan log error pertama; jangan menganggap adanya file lama sebagai hasil build baru.
5. Untuk APK release, periksa metadata package/version dan tanda tangan menggunakan alat Android SDK yang sesuai. Jangan membuka atau menyalin isi secret signing.
6. Catat perubahan yang benar-benar masuk dalam release notes.

## Publikasi

Rilis GitHub harus memakai tag versi, asset bernama tepat `Versa-X.Y.Z.apk`, status latest, dan bukan prerelease. Updater membandingkan versi tag dengan versi aplikasi, lalu mengunduh asset APK. Perubahan nama file dapat membuat updater gagal menemukannya. Jangan force push atau mengganti tag rilis yang sudah diterbitkan tanpa alasan dan koordinasi owner.
