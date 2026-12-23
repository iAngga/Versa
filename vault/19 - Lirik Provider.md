# Lirik Provider — Detail Implementasi

## Jenis sumber di kode

`LyricsProvider` berada di `shared/.../model/Models.kt`. User-configurable list saat ini: LiMusic, Lyprio, BetterLyrics, lrc.red, Unison, LRCLIB, KuGou, Paxsenix. Fallback yang ditaruh setelah daftar pengguna: YouTube subtitles dan YouTube. Enum juga memuat AUTO, USER, SimpMusic; SimpMusic dipakai dalam konteks video tertentu. Settings menyimpan order CSV dan enabled providers; parser menjaga kompatibilitas legacy token yang retired.

Daftar ini menggambarkan implementasi pada checkout yang diaudit; jangan mengasumsikan semua provider selalu online/aktif/tersedia di semua konfigurasi. Pemetaan API/file ada pada `shared/.../api/lyrics/` dan registrasi/repository di `shared/.../repository/LyricsRepository.kt`.

## Proses pencarian

LyricsRepository mengorkestrasi lookup, hasil cache, user-selected/local lyrics, provider order, timing preference, timeout/error, negative-cache expiry, pemilihan provider eksplisit, dan hasil fetch. Ada lookup berdasar video ID serta context metadata title/artist/duration/album untuk provider tertentu. Perubahan pencarian harus mempertahankan pilihan User/local dan aturan cache; jangan langsung memanggil provider dari UI.

Ketika user memilih hasil provider, repository menyimpan hasil terpilih sebagai lyrics untuk video ID; user lyrics dapat di-stash lalu dipulihkan ketika pilihan User kembali. Hasil cache dapat tetap offline tersedia. Cache miss juga memiliki lookup key/expiry agar hasil kosong tidak perlu diminta terus-menerus; key dipengaruhi konteks, daftar provider, video context dan preferensi word timing.

## Format kanonik

Provider umumnya menghasilkan teks MLX yang diparse menjadi `MlxDocument`: metadata sumber/versi, song, agents, lines, song parts, warna opsional. `LyricsEntry` punya waktu baris, teks, daftar `WordTimestamp` opsional, agent, endTime, flag background, translation, romanized text/words, song part, background text/translation, translation language/mode, dan `VersaRuby`. Word timing punya text/start/end, trailing-space, background dan line-timed flags.

`LyricsTimingKind`: `UNSYNCED`, `LINE_SYNCED`, `WORD_SYNCED`. “Provider mampu word sync” tidak berarti hasil setiap lagu punya word timing. UI harus mengklasifikasi hasil yang benar-benar didapat, bukan hanya provider.

## Provider dan transform

- LiMusic: per-video request, MLX map, metadata/word/singer/translation/romanization jika tersedia; [[08 - LiMusic]].
- KuGou: KRC decoder dan LRC path.
- Lyprio: dapat expose subprovider/source attribution.
- YouTube subtitle/YouTube: akhir fallback list.
- LrcLib, BetterLyrics, lrc.red, Unison, Paxsenix: adapters masing-masing.
- SimpMusic: dipertimbangkan pada video context.
- USER/local: editor dan hasil yang dipilih/tersimpan.
- Translation client, AI provider presets/model catalog, romanizer/furigana, retimer: transform/fitur tambahan di lyrics API package.

Provider-specific behavior mesti dibaca file adapter. Jangan menggeneralisasi kebijakan endpoint atau data yang dikirim dari satu provider ke semua provider.

## Rendering dan sync

VersaPlayerParts menggambar line/word progress berdasarkan playback position. Timing perlu clipping dan tidak boleh “dikompresi” menjadi sync presisi ketika ada gap. Line-only boleh diperkirakan; word sync hanya bila timing benar. Duet/background vocals dan CJK/Thai memiliki path khusus. Lyric Orbit menerima data/clock melalui bridge dan dapat memperlihatkan lirik di atas app lain.

## Tambahan dan edge cases

Romanisasi, terjemahan, automatic translation, furigana, singer/agent color, bagian lagu, instrumental line, vocal sync eksperimental, share card dan manual lyric editing adalah bagian UX/transform terkait. Uji perubahan terhadap empty, malformed, duplicate, out-of-order timings, missing end, line-only, background-only, slow/failing provider, quick seek, pause/resume, song change, cache/user override. Jangan memasukkan lirik nyata berhak cipta ke docs/test fixture yang tidak berizin.

## Source clarity note

Di `KuGouLyricsProvider`, KRC dicoba lebih dulu dan kode menyebut timing per kata/per karakter; LRC adalah fallback. Namun enum capability `LyricsProvider.supportedTimingKinds` di `model/Lyrics.kt` mencantumkan KuGou sebagai line-synced. Parser/repository juga dapat mengklasifikasi hasil aktual dari isinya. Karena itu dokumentasi UI/bug sebaiknya mengikuti `lyricsTimingKind(parsedResult)` aktual, bukan hanya capability enum. Ini contoh mengapa klaim vault perlu diperiksa terhadap beberapa lapisan source.

LiMusic request memasukkan video ID pada path dan title/artist serta durasi bulat detik sebagai query parameter saat tersedia. Jawaban diparse sebagai JSON MLX; instrumental atau lines kosong menghasilkan null. Authors dibatasi lima pada atribusi curator. Detail kontrak luar tetap dapat berubah.
