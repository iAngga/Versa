# Validasi dan Kualitas

Catatan repo menyebut debug build berhasil 2026-12-04 untuk batch fitur lirik/player. Rilis 2.1.3 dibuat dan APK diverifikasi sebagai `com.versa.music`, versionName `2.1.3`, versionCode `6`, file `Versa-2.1.3.apk`. Build sukses bukan bukti pengujian manual semua perangkat/provider.

Checklist: compile target Android relevan; cek lirik saat ganti lagu/seek/offset/fallback/overlay; cek layar loading/kosong/error/teks panjang/navigasi; pertimbangkan migrasi DB; pada rilis periksa package, versi, signature, nama APK dan notes. Jangan mengklaim tes yang belum dilakukan. Jangan build kecuali owner meminta. Lihat [[10 - Build dan Rilis]].

## Matriks pemeriksaan manual yang disarankan

| Area | Skenario |
|---|---|
| Playback | play/pause, next/previous, queue, seek, reconnect, error stream |
| Lirik | provider kosong/lambat, line-only/word timing, ganti lagu, offset, bahasa CJK/Thai, duet |
| Lyric Orbit | permission, hidup/mati, rotasi, app di foreground, stop service |
| Library | playlist kosong/besar, reorder, multi-select, cover hilang |
| Import | link valid/tidak valid, duplikat, item tak tersedia, cancel, restore |
| Update | tidak ada update, asset benar/salah, jaringan gagal, versi lebih baru |
| UI | ukuran layar, teks Indonesia, kontras, loading/error/empty, navigasi kembali |

Ini checklist dokumentasi, bukan klaim bahwa pengujian di atas telah dilakukan. Simpan bukti versi perangkat, build, langkah dan hasil bila suatu pemeriksaan benar-benar dijalankan.

## Test source sets

Repo mempunyai direktori test untuk common (`shared/src/commonTest`), Android (`androidTest`/instrumentation dan Android host test), desktop, serta iOS; Gradle scripts juga membuat beberapa fixture/schema untuk pengujian. Keberadaan test tidak berarti semuanya dijalankan di task build release. Saat user meminta verifikasi, pilih task yang spesifik dan laporkan tepat target/hasilnya.
