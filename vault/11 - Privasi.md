# Privasi dan Keamanan

Jangan commit `keystore.properties`, keystore, password, token OAuth/API atau credential. Jangan menyalin ke log, issue, source atau dokumentasi.

Aplikasi dapat berkomunikasi dengan YouTube Music, lirik, integrasi, share pages dan GitHub updater. LiMusic menerima ID video untuk pencarian. Jangan klaim semua data lokal tanpa memeriksa alur aktual. Preferensi dan riwayat mendukung fitur lokal; lihat schema Room.

Validasi URL/file, pasang timeout dan batas respons, hindari log token/lirik penuh, tinjau permission/dependency baru. Catatan ini bukan kebijakan privasi publik; URL privasi aplikasi masih tercatat sebagai gap upstream ([[14 - Gap dan Roadmap]]).

## Model ancaman praktis

Risiko yang relevan: credential tersimpan di Git/log; URL atau file input tidak tervalidasi; respons jaringan terlalu besar/lambat; parser menerima data malformed; konten eksternal muncul seolah-olah dipercaya; backup menyertakan data sensitif; serta share intent membuka konten/tujuan tidak terduga. Gunakan allowlist/validasi, timeout, batas data, penanganan error, dan minimisasi log.

Untuk laporan kerentanan, ikuti `SECURITY.md` di root repo. Jangan publikasikan detail yang dapat dieksploitasi sebelum mengikuti alur keamanan proyek. Jangan masukkan rahasia atau data akun dalam laporan.
