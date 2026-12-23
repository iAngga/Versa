# Domain Fitur Versa

Catatan ini merangkum aplikasi sebagai rangkaian tugas pengguna dan menunjukkan domain kode. Daftar menggabungkan README produk, AGENTS owner guide, inventaris source; detail implementasi dapat berubah.

## Akun, Home, dan penemuan

Aplikasi mengakses YouTube Music melalui implementasi upstream. Home menampilkan shelf dan hero Versa; search, browse mood/genre, library, album, artist, playlist dan podcast melengkapi discovery. Signed-out user memiliki entry sign-in dari avatar. Google sign-in dijalankan dalam web flow; jangan mendeskripsikannya sebagai native OAuth picker.

Filter konten meliputi preferensi explicit, video, podcast, durasi dan bahasa/negara, serta opsi blocklist tertentu. Detail perilaku ada di settings/model, bukan sekadar visual UI. Lokasi awal: `shared/.../ui/screens/HomeContent.kt`, `androidApp/.../ui/screens/HomeScreen.kt`, viewmodels `HomeViewModel`, `SearchViewModel`, `BrowseViewModel`, dan `LibraryViewModel`.

## Katalog dan library

Halaman album/artis/playlist membaca metadata dan relasi lagu. Library juga mendukung local/downloaded media. History, recognition history, downloads, podcast library, auto playlists, dan browse merupakan alur terpisah. Playlist Versa memberi multi-select, reorder, search, custom cover (collage empat lagu atau gallery, disimpan lokal).

## Player

Player menampilkan artwork, metadata, transport, progress/seek, lyrics dan next-up. Queue dapat diurut ulang; shuffle/repeat/persistent queue adalah bagian state playback/preferences. Aksi menu media mencakup tindakan item dan kontrol audio kontekstual. Mini-player dan full player memiliki variasi tampilan/konfigurasi.

## Pendamping musik

- **Versa Pulse:** cerita ringkas bulanan dari listening history dengan jendela tampilan yang diterapkan kode.
- **Statistics:** waktu, chart, kalender, jam/hari, kebiasaan, listening type dan top entities; sumber utama ialah riwayat lokal.
- **Versa Prism:** UI equalizer di atas kemampuan audio platform.
- **Lyrics share:** kartu gambar rasio 3:4 dan share sheet Android dengan Versa song link; user memilih bagian lirik di UI.
- **Lyric Orbit:** overlay lyrics di sekitar punch-hole; lifecycle berbeda dari layar player.
- **Song recognition:** ada layar/history/komponen Android untuk pengenalan lagu.
- **Listen Together:** lobby, room dan queue bersama; jangan menyebut chat karena tidak ada.

## Audio dan konektivitas

Source mengandung playback service, audio downloads/offline, sleep timer, equalizer, cast, Android Auto, widgets, scrobbling, Discord, device connect, Listen Together, dan pengelolaan notification. Beberapa area bisa memakai implementasi upstream dan belum bergaya Versa sepenuhnya. Lihat [[18 - Playback dan Audio]], [[22 - Layanan Eksternal]], dan [[23 - UI Android]].

## Preferensi

Settings dibagi antara shared settings registry dan halaman khusus Android. Kelompok penting: account/auth, content discovery/filter, appearance/layout, player/audio, lyrics, integrations, backup/storage, updater/about, developer/debug tools. Jangan mengasumsikan semua preferensi yang ada punya UI Versa; periksa registry dan screen implementation.

## Cakupan

Fitur yang listed di README/root guide adalah ringkasan, bukan bukti setiap alur tersedia di setiap build variant. Catatan known gaps di [[14 - Gap dan Roadmap]].
