# Provider LiMusic

Versi 2.1.3 menambahkan `LyricsProvider.LIMUSIC`, integrasi baca saja ke `https://lyrics.limusic.app/v1/lyrics/{videoId}`. Source: `shared/src/commonMain/kotlin/com/metrolist/shared/api/lyrics/LimusicLyricsProvider.kt`.

Validasi ID video tepat 11 karakter; timeout 2 detik; respons dibatasi 2 MiB. Memetakan lirik, timing baris/kata, vokal, terjemahan, romanisasi dan author bila tersedia. Mengikuti urutan/enabled provider dan fallback.

Integrasi tidak membuat akun, kontribusi, vote atau mengubah katalog. Tidak menjamin lagu cocok atau timing kata tersedia. Request pencarian mengirim ID video ke server LiMusic. Jangan log teks lirik penuh. Lihat [[03 - Lirik]] dan [[11 - Privasi]].

## Alur diagnosis LiMusic

1. Periksa video ID yang dipakai player dan pastikan formatnya valid.
2. Pastikan LiMusic enabled dan urutannya di sumber lirik.
3. Bedakan timeout/network error, respons tak valid, tidak ada hasil, dan hasil valid tanpa word timing.
4. Periksa fallback provider dan apakah provider berikutnya memang enabled.
5. Bandingkan waktu baris/kata dengan playback dan offset; jangan simpulkan sinkronisasi buruk hanya dari teks yang ditemukan.

Perubahan endpoint/kontrak harus diperiksa terhadap implementasi dan layanan aktual. Batas timeout/ukuran adalah perlindungan parsing, bukan jaminan endpoint selalu sehat. Hasil eksternal harus ditampilkan sebagai data sumber dan tidak dianggap telah diverifikasi oleh Versa.

## Request dan hasil LiMusic (source lokal)

Adapter mengirim `GET /v1/lyrics/{videoId}`, `Accept: application/json`, user agent aplikasi, query `title`, `artist`, dan `duration` dalam detik bila durasi positif. ID harus cocok `^[A-Za-z0-9_-]{11}$`; timeout konstan 2000ms; pembacaan body dibatasi 2 MiB. JSON mengabaikan key yang tidak dikenal. Respons instrumental atau daftar line kosong diperlakukan sebagai no-result. Source ID dan hingga lima author dibawa ke metadata MLX. Start/end/word/agent/bg/translation/romanization dipetakan jika tersedia.

Hal ini menjelaskan implementasi checkout, bukan jaminan schema service selamanya. Provider mengembalikan null untuk beberapa kondisi gagal/no-result; repository menentukan timeout umum, cache, fallback dan cara menampilkan error.
