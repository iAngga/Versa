# Panduan Pengguna Versa

Panduan ini berdasarkan README publik dan UI yang didokumentasikan. Nama/menu dapat berubah; bila teksnya berbeda, gunakan UI build yang terpasang dan source terkini.

## Instalasi dan mulai pakai

1. Buka [GitHub Releases Versa](https://github.com/rendiataya/Versa/releases/latest) dan ambil APK asset release.
2. Buka APK. Android mungkin meminta izin install unknown apps untuk browser/file manager.
3. Buka Versa. Akun tidak diwajibkan untuk mulai mencari dan memutar musik; sign in digunakan untuk akun/library personal sesuai layanan.
4. Internet dibutuhkan untuk katalog/streaming. Downloaded media bisa dimainkan offline.

Root README menyebut Android 7.0+, sesuai `minSdk=24` pada checkout yang didokumentasikan, dan ukuran rilis sekitar 16 MB; ukuran dapat berubah per versi.

## Akun dan library

Sign in bersifat opsional. README menjelaskan login dapat menyinkronkan playlist, likes, album, artist dan mempersonalisasi Home. Alur sign-in menggunakan web sign-in. Jangan masukkan credential akun ke vault atau laporan bug.

## Cari dan putar

Gunakan Home/shelves, Search, Library, Browse, album, artist atau playlist. Pilih item untuk membuka konteks atau mulai playback. Player menyediakan play/pause, skip, progress/seek, queue dan menu item. Playlist dapat memuat, mengurutkan, memilih banyak lagu dan memakai cover custom.

## Lirik

Buka player dalam lyrics mode dan gunakan menu lirik untuk memilih sumber, refetch, edit/copy, offset, display translation/romanization dan opsi timing yang tersedia. Provider preference mengatur urutan dan enabled status. LiMusic dapat dicoba sebagai provider komunitas berdasarkan video ID; bila tidak menemukan hasil, provider enabled lain dapat fallback. Ketepatan bergantung source dan versi rekaman.

Jika lirik tidak muncul: cek internet, provider aktif/order, lagu/video ID, dan hasil provider. Jika teks muncul tapi fill tidak mengikuti kata, periksa apakah hasil punya word timing atau hanya line timing; cek offset. Estimasi timing baris bukan timing kata asli.

## Lyric Orbit (floating lyrics)

Fitur off secara default. Aktifkan di Settings → Lyrics (label/struktur menu dapat berubah), lalu izinkan Versa menampilkan di atas aplikasi lain jika Android meminta. Overlay membungkus area kamera depan. Jika tak muncul: cek toggle dan overlay permission, uji di portrait, periksa apakah lagu memiliki lirik. Overlay disembunyikan di landscape.

## Bahasa, Profile dan alat

Settings → Content → App language memilih English (default) atau Bahasa Indonesia menurut README. Profile memuat tile statistik, Versa Pulse, integrasi dan Versa Prism. Statistics merangkum riwayat; recap Pulse hanya muncul sesuai periode penjadwalan di implementasi.

Versa Prism membuka equalizer. Integrations hub menyediakan layanan yang terhubung. Listen Together menyediakan lobby/room dan queue, bukan chat.

## Import, backup dan update

README menyebut import playlist dari Spotify, Apple Music, Deezer, Tidal, Amazon Music, serta file. Ikuti picker/progress di UI; job tertentu dapat dibatalkan. Backup/restore ada di Settings. Sebelum restore, baca konfirmasi UI karena dapat mengubah data lokal.

Updater memeriksa release Versa dan menampilkan prompt/notifikasi. Bila tidak muncul, cek versi terbaru dan koneksi. Jangan memasang APK debug sebagai pengganti release tanpa memahami suffix package/data terpisah.

## Catatan layanan

Aplikasi streaming memakai layanan pihak ketiga; README mengingatkan penggunaan dapat bertentangan dengan ketentuan layanan upstream. Vault ini bukan pengganti privacy policy dan bukan dukungan resmi platform musik.
