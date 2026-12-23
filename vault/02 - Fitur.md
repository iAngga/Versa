# Peta Fitur

| Area | Kemampuan tercatat |
|---|---|
| Home | Fusion hero, rak konten, shuffle/identifikasi |
| Player | Sleeve vinyl, jendela lirik, wave seek, up-next |
| Karaoke | Fill kata/suku, scroll halus, tap seek, duet, CJK/Thai per karakter |
| Lirik | Picker provider, urutan/enabled, LiMusic dan provider lain |
| Lyric Orbit | Overlay punch-hole, timing, off default, tersembunyi landscape |
| Media | Album, playlist, artis, history, mood/genre, queue, recognition |
| Playlist | Multi-select, reorder, search, cover lokal kustom |
| Profile | Statistik, Pulse, YouTube/Spotify/integrations/Prism |
| Statistics | Durasi, chart, kalender, jam/hari, kebiasaan, top list |
| Audio | Versa Prism equalizer |
| Listen Together | Lobby dan room dengan queue; tanpa chat |
| Integrasi/import | Discord, Last.fm, ListenBrainz, Spotify picker, backup/import |
| Update | GitHub Releases Versa dan tawaran APK |

Keberadaan kode bukan bukti semua skenario sudah diuji perangkat. Lihat [[12 - Kualitas]].

## Detail tiap area

### Home dan media

Home memadukan konten rekomendasi/rak dengan Fusion hero. Tap tombol orb memulai shuffle; tahan menjalankan identifikasi. Halaman album/artis/playlist menyediakan konteks katalog, sedangkan search, browse mood/genre, queue, history, dan recognition melengkapi penemuan serta pemutaran.

### Player dan queue

Player memakai komponen bersama untuk kontrol dan visual. Menu media menampung aksi lagu/album serta akses volume, EQ, speed, sleep timer, dan download bila tersedia. Queue merupakan representasi item berikutnya; aksi pengurutan atau pemilihan item harus menjaga indeks pemutaran.

### Library dan playlist

Playlist mendukung multi-select, drag reorder, pencarian, dan cover yang disimpan di perangkat. Cover dapat dibuat dari collage lagu atau gambar gallery. Riwayat dan playlist lokal terikat dengan penyimpanan aplikasi; backup/restore mengikuti alur Android yang tersedia.

### Profil dan statistik

Profile menyediakan tile statistik, Versa Pulse, dan pintasan layanan. Statistics membaca riwayat: waktu dengar, pola kalender/jam/hari, kebiasaan, listening type, dan daftar top. Pulse menyusun kartu cerita bulanan dengan jendela yang ditetapkan implementasi (tercatat: tujuh hari sebelum akhir bulan sampai tanggal tujuh bulan berikutnya).

### Audio, overlay, dan sosial

Versa Prism adalah UI equalizer. Lyric Orbit adalah service overlay Android. Listen Together memiliki lobby dan room serta up-next queue, tanpa chat.

Status ini menjelaskan cakupan kode, bukan dukungan semua perangkat/akun. Rujuk [[12 - Kualitas]] dan [[14 - Gap dan Roadmap]].
