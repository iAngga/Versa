# Pemecahan Masalah Versa

Panduan triage awal. Catat versi app, Android version, langkah reproduksi dan hasil yang diharapkan. Jangan minta password, cookie, token, database pribadi, atau lirik lengkap.

## App tidak bisa dipasang / update

- Pastikan APK berasal dari release resmi repo owner dan asset cocok dengan versi.
- Android dapat meminta izin install unknown apps untuk aplikasi yang membuka APK.
- Jangan campur debug (`com.versa.music.debug`) dengan production package dan mengira keduanya satu instalasi/data.
- Bila updater tidak menemukan release, periksa versionName/tag dan asset filename `Versa-X.Y.Z.apk`; jangan mencoba mengganti nama asset secara acak.

## Sign-in dan library

- Browse/search/play tanpa akun dapat tersedia; fitur personalisasi/sync membutuhkan sign-in.
- Web sign-in dapat gagal karena network/browser/WebView/session. Hindari mengirim credential atau cookie ke support.
- Library tidak berubah setelah sign-in? Pastikan account/session yang benar dan online; cek account state dan source logs yang aman.

## Streaming / audio

- Bedakan masalah koneksi, resolver stream/token, geoblocking/client availability, OS audio focus, format/download, dan playback service.
- Restart app/stream boleh menjadi langkah pengguna, tetapi jangan menghapus local database/download sebagai tebakan pertama.
- Lihat `PlaybackEventLog`/error detail bila ada; redaksi identifier/session sebelum dibagikan.

## Lirik

- Kosong: cek provider enabled/order, network, video ID, pencarian ulang, fallback.
- Salah versi: provider dapat mencocokkan judul/artist/duration berbeda; ubah sumber atau pilih hasil yang cocok.
- Teks tanpa animasi kata: hasil mungkin line-synced/unsynced, bukan word-synced.
- Lari waktu: periksa seek state, global/per-song offset, apakah source timing benar, dan mode vocal sync eksperimental.
- Lyric Orbit tidak terlihat: toggle, draw-over permission, portrait orientation, service lifecycle.
- Terjemahan/romanisasi tidak tampil: data source dapat kosong; setting dan language target dapat memengaruhi fallback.

## Download, import, backup

- Offline play membutuhkan file audio selesai diunduh dan masih tersedia; cek storage dan download state.
- Import gagal per lagu tidak selalu berarti seluruh job gagal. Perhatikan progress, match results, dan item yang tidak ditemukan; jangan menekan restore berulang tanpa mengecek hasil.
- Backup restore dapat perlu restart. Pastikan file valid dan pahami konfirmasi overwrite.

## UI dan statistik

- Jika angka statistik tampak salah, cek date range/timezone, riwayat yang dihapus, exclusions, dan event recording; metrik yang tidak dicatat tidak bisa dihitung.
- Jika label terpotong, catat bahasa, ukuran font/density dan ukuran layar. UI bilingual dapat mempunyai panjang teks berbeda.
- Jika navigasi kembali ke layar salah, laporkan entry point dan urutan back; player/sheet/Prism punya stack context.

## Untuk developer

Sebelum menghapus cache atau generated data, baca error lengkap dan root-cause path. Jangan menghapus database pengguna. Build cache recovery (KSP/Gradle) harus mengikuti gotchas di AGENTS. Jangan memulai build tanpa izin owner. Catat apakah diagnosis hanya statik dari source atau benar-benar diuji.
