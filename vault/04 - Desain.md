# Sistem Desain Versa

Warna utama: latar `#08080A`, teks `#F4F3EE`, lilac `#C9B8FF`, glow `#E6DEFF`, cyan `#7FE3FF`/`#00C2FF`, ungu `#7B2FF7`, pink `#FF3D7F`, danger `#FF6F8A`, sukses `#38EF7D`, gold `#FFD200`. Teks sekunder cream sekitar 55% alpha.

Glass: putih 5–8% fill, border 11–16%, radius 20–30dp, glow radial. Tombol utama pill cream/teks gelap; sekunder glass; switch lilac.

Font Plus Jakarta Sans. Judul ExtraBold; caption 11sp bold uppercase tracking 1.5–1.8sp. Ikon `VersaLineIcons`, grid 24, rounded stroke 1.75; ikon aktif bisa terisi. Gunakan `VersaPressable` untuk spring press dan `vt("English", "Indonesia")` untuk teks Versa. Default bahasa Inggris. Jangan gunakan emoji sebagai ikon UI. Periksa kontras, area sentuh, teks panjang dan state kosong/error/loading.

## Aturan pemakaian

Jaga hierarki visual: satu judul/aksi utama per layar, label seksi sebagai konteks, dan secondary text dengan alpha yang cukup terbaca. Hindari menumpuk glow sehingga teks dan artwork kehilangan kontras. Border glass harus tetap terlihat pada latar gelap.

Komponen yang sudah ada lebih baik digunakan kembali daripada membuat varian tanpa kebutuhan. Slider biasa mengikuti VersaSlider; seek bar player adalah pengecualian dengan treatment khusus. Gunakan ikon dari keluarga Versa dan pemetaan sentral; jangan mencampur keluarga ikon untuk aksi setara.

Sebelum implementasi layar baru, alur proyek meminta tiga alternatif HTML dan PNG render untuk owner memilih. Untuk layar yang sudah memiliki pola, ikuti pola tersebut dan dokumentasikan perbedaan yang memang diperlukan.
