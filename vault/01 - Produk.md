# Produk Versa

Versa memutar musik YouTube Music melalui basis kode Metrolist dengan desain Versa dan fitur lirik, Lyric Orbit, statistik, impor playlist, serta integrasi layanan.

Pekerjaan utama: menemukan musik lewat Home/search/library; memutar lagu dan mengelola antrean; mengikuti lirik; mengatur preferensi, integrasi, impor, dan statistik.

Versa bukan penyedia katalog atau jaminan lirik. Hasil tergantung layanan upstream, jaringan, kecocokan rekaman, dan provider. Integrasi tidak menyiratkan afiliasi resmi. ID aplikasi `com.versa.music` tidak boleh diganti. Lisensi GPL-3.0; pertahankan kredit di LICENSE, README, dan About.

Untuk layar baru: tiga mock HTML, render PNG, owner memilih, lalu implementasi. Lihat [[04 - Desain]].

## Pengalaman produk

### Navigasi utama

App shell mengatur tab, top bar, sheet, dan perpindahan ke halaman. Home menawarkan akses cepat ke konten dan aksi orb. Profile mengumpulkan statistik dan pintasan ke Pulse, integrasi, serta Prism. Halaman album, playlist, artis, riwayat, pencarian, dan queue mempertahankan alur musik sebagai tugas utama.

### Pemutaran

Player menggabungkan informasi lagu, artwork, progress/seek, kontrol transport, antrean berikutnya, dan lirik. Saat lagu berubah, viewmodel memuat ulang lirik. Seek atau posisi playback harus tercermin dalam clock lirik supaya animasi tetap sesuai audio.

### Bahasa dan akses

Bahasa aplikasi default Inggris; pengaturan juga menyediakan Bahasa Indonesia. Teks baru mengikuti helper `vt`. Jangan hanya menguji teks Inggris: label panjang Indonesia dapat mengubah ukuran dan pemotongan layout.

Untuk area fitur spesifik lihat [[02 - Fitur]], [[03 - Lirik]], dan [[04 - Desain]].
