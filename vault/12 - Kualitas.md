# Validasi dan Kualitas

Catatan repo menyebut debug build berhasil 2026-12-04 untuk batch fitur lirik/player. Rilis 2.1.3 dibuat dan APK diverifikasi sebagai `com.versa.music`, versionName `2.1.3`, versionCode `6`, file `Versa-2.1.3.apk`. Build sukses bukan bukti pengujian manual semua perangkat/provider.

Checklist: compile target Android relevan; cek lirik saat ganti lagu/seek/offset/fallback/overlay; cek layar loading/kosong/error/teks panjang/navigasi; pertimbangkan migrasi DB; pada rilis periksa package, versi, signature, nama APK dan notes. Jangan mengklaim tes yang belum dilakukan. Jangan build kecuali owner meminta. Lihat [[10 - Build dan Rilis]].
