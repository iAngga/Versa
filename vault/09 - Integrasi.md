# Integrasi dan Import

Integrations hub: Discord, Last.fm, ListenBrainz. Spotify picker mendukung pemilihan/impor playlist. Listen Together memakai server/link upstream Metrolist dan tidak punya chat. YouTube Music login memakai Google web sign-in. Import/backup memiliki kartu progres yang dapat dibatalkan.

Share lagu: `https://versa.rendiataya.my.id/s/?v=ID`; playlist `/p/?list=ID`. GitHub Pages mengarahkan ke app lewat intent; pemetaan ada di `versaLinkToYouTube`.

Layanan eksternal bisa menggunakan token/API key; jangan commit credential. Periksa implementasi masing-masing alur. Lihat [[11 - Privasi]] dan [[14 - Gap dan Roadmap]].

## Jenis integrasi

Integrasi dapat berupa sign-in/session, pencarian data, import playlist, share intent, atau protocol Listen Together. Masing-masing memiliki permission dan data flow berbeda. Memutuskan koneksi perlu menghapus/menonaktifkan credential yang dikelola app bila fitur itu tersedia; menghapus cache tidak selalu menghapus token.

### Import

Import membaca URL/ID atau pilihan layanan, mem-parse item, menampilkan progres, lalu membuat/menambahkan playlist lokal sesuai alur. Item yang tidak tersedia, duplikat, urutan, pembatasan API, dan pembatalan harus ditangani. Jangan mengklaim format yang didukung selain yang benar-benar diimplementasikan oleh parser/importer.

### Share

Custom domain mengarahkan link song/playlist ke aplikasi lewat intent. Jika aplikasi tidak terpasang, halaman web menjadi fallback. IDs di query string merupakan identifier konten, bukan credential.
