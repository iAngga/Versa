# Versa.

Versa adalah pemutar musik Android untuk YouTube Music, berbasis fork Metrolist yang didesain ulang. Pengalaman utama mencakup pencarian dan pemutaran, library, lirik karaoke, overlay Lyric Orbit, playlist/import, statistik, serta integrasi.

| Fakta | Nilai yang tercatat di checkout |
|---|---|
| Produk/platform yang dirawat | Versa Android |
| Application ID | `com.versa.music`; debug `com.versa.music.debug` |
| `versionName` / `versionCode` | 2.1.3 / 6 |
| Android `minSdk` / `targetSdk` | 24 / 37 |
| Lisensi upstream | GPL-3.0; Metrolist credits dipertahankan |
| Repo | [rendiataya/Versa](https://github.com/rendiataya/Versa) |

Nilai versi/SDK di atas harus dicek lagi di `gradle.properties` dan `androidApp/build.gradle.kts` saat dokumentasi dipakai kemudian. Codebase juga berisi desktop/iOS source warisan; owner menetapkan Android sebagai fokus Versa.

## Jalur baca

- Pengguna: [[01 - Produk]] → [[02 - Fitur]] → [[27 - Panduan Pengguna]].
- Handoff/AI: [[16 - Handoff AI]] → [[05 - Arsitektur]] → [[15 - Peta Source]].
- Audio/lirik: [[18 - Playback dan Audio]] → [[19 - Lirik Provider]] → [[03 - Lirik]] → [[08 - LiMusic]].
- Data/integrasi: [[20 - Data dan Preferensi]] → [[21 - Impor Backup dan Share]] → [[22 - Layanan Eksternal]].
- Rilis: [[10 - Build dan Rilis]] → [[13 - Riwayat Rilis]] → [[12 - Kualitas]].
- Batas dan diagnosis: [[14 - Gap dan Roadmap]] → [[26 - Pemecahan Masalah]].

## Prinsip produk dan contributor

Jaga posisi lirik mengikuti playback aktual; jangan membuat timing palsu tampak presisi. Ikuti identitas Versa dan lisensi upstream. Jangan mass-rename `com.metrolist.*`. Owner ingin Bahasa Indonesia, desain layar baru disetujui melalui mock dulu, versi/build dikendalikan owner, dan task selesai di-commit/push sesuai `AGENTS.md`.
