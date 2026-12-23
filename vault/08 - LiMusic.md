# Provider LiMusic

Versi 2.1.3 menambahkan `LyricsProvider.LIMUSIC`, integrasi baca saja ke `https://lyrics.limusic.app/v1/lyrics/{videoId}`. Source: `shared/src/commonMain/kotlin/com/metrolist/shared/api/lyrics/LimusicLyricsProvider.kt`.

Validasi ID video tepat 11 karakter; timeout 2 detik; respons dibatasi 2 MiB. Memetakan lirik, timing baris/kata, vokal, terjemahan, romanisasi dan author bila tersedia. Mengikuti urutan/enabled provider dan fallback.

Integrasi tidak membuat akun, kontribusi, vote atau mengubah katalog. Tidak menjamin lagu cocok atau timing kata tersedia. Request pencarian mengirim ID video ke server LiMusic. Jangan log teks lirik penuh. Lihat [[03 - Lirik]] dan [[11 - Privasi]].
