# Lirik dan Sinkronisasi

Alur: lagu/videoId → urutan provider → model lirik bersama → posisi playback + offset → karaoke/Lyric Orbit. `PlayerViewModel` meminta lirik ketika lagu berubah; parser mengikuti preferensi provider dan dapat fallback.

Clock lirik membaca posisi playback aktual setiap frame; player dan Lyric Orbit memakai clock yang sama. Timing kata yang tidak dipercaya tidak diregangkan agar tampak presisi; fallback dapat menyorot satu baris. Timing baris saja memerlukan estimasi. KuGou KRC dapat menyediakan timing karakter. CJK/Thai diproses per karakter; Jepang dapat menampilkan furigana.

`VersaKaraokeLine` menggambar fill, scroll mengikuti baris, tap untuk seek. Metadata vokal menempatkan lead kiri, vokal kedua kanan, grup di tengah. Menu lirik berisi sumber/refetch/edit/copy, terjemahan/romanize, offset dan vocal sync.

Lyric Orbit adalah overlay Android di sekitar punch-hole, membagi teks kiri/kanan, tersembunyi di landscape dan nonaktif default. Kualitas lirik tergantung kecocokan versi lagu dan data provider. Terjemahan dapat kosong/keliru. Lihat [[08 - LiMusic]].

## Provider dan model

Provider adalah adapter yang mengambil hasil dari sumber tertentu lalu menormalkan struktur ke model aplikasi. Urutan provider berarti sumber prioritas dicoba lebih dulu; status enabled mengizinkan/menonaktifkan sumber. Sumber berbeda memiliki cakupan katalog, bahasa, format timing, dan ketahanan jaringan yang berbeda. Picker ada di player sehingga pengguna dapat mengubah sumber tanpa mencari halaman setting terpisah.

Kegagalan jaringan, hasil kosong, parse error, dan hasil tanpa timing adalah kondisi yang berbeda. UI sebaiknya tidak menyamakan “provider gagal” dengan “lagu tidak punya lirik”. Refetch mengulang pencarian; edit/copy adalah tindakan atas hasil dan tidak mengubah katalog provider kecuali ada API eksplisit.

## Offset dan vocal sync

Offset manual menggeser waktu efektif lirik. Fitur vocal sync eksperimental memakai deteksi onset vokal dari PCM untuk mengoreksi offset dan mempace fill pada mode line-synced. Deteksi dapat terpengaruh instrumental, noise, volume, atau karakter lagu; hasilnya bukan ground truth. Uji dengan mode dimatikan maupun aktif.

## Kasus tepi

Perhatikan jeda instrumental (dot/interlude), baris tanpa timestamp, rentang waktu terbalik/kosong, timestamp di luar durasi, teks RTL, kana/kanji, Thai, dua penyanyi, lagu yang sama dengan versi berbeda, seek cepat, pause/resume, pergantian sumber, dan hasil provider lambat. Jangan menyisipkan lirik lagu nyata ke source atau dokumentasi.
