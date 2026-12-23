# Android

Application ID produksi `com.versa.music`, debug `com.versa.music.debug`; jangan ubah. Shell/navigation `androidApp/.../ui/MetrolistApp.kt`; layar Versa `androidApp/.../ui/screens/Versa*.kt`; Lyric Orbit `androidApp/.../playback/FloatingLyricsService.kt`; import playlist `androidApp/.../playlistimport/`; Spotify picker `androidApp/.../spotifyimport/`; updater `androidApp/.../update/AppUpdateManager.kt`.

Lyric Orbit nonaktif default dan tersembunyi landscape. Updater membaca GitHub Releases. Signing release membaca konfigurasi lokal rahasia; jangan commit. Lihat [[10 - Build dan Rilis]].

## Siklus hidup fitur Android

Saat startup, app menginisialisasi dependency dan memulihkan state yang diperlukan. Navigasi dan layar berada dalam app shell; service playback/overlay memiliki lifecycle terpisah dari composable. Karena itu, tutup layar tidak otomatis berarti playback/service berhenti. Ketika mengubah overlay, pertimbangkan permission tampil di atas aplikasi lain, status enabled, orientasi, dan cleanup service.

APK debug menggunakan suffix package berbeda. Jangan memasang asumsi bahwa data atau sign-in debug dan release selalu berbagi konfigurasi. Release ditandatangani dengan kunci owner; rotasi atau kehilangan kunci dapat memutus kemampuan update bagi pengguna.

Widget dan notifikasi tertentu masih bergaya upstream; lihat gap. Jangan mengubah manifest permission tanpa memeriksa dampak distribusi dan kebutuhan fitur.
