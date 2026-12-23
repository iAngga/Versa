# Lirik dan Sinkronisasi

Alur: lagu/videoId → urutan provider → model lirik bersama → posisi playback + offset → karaoke/Lyric Orbit. `PlayerViewModel` meminta lirik ketika lagu berubah; parser mengikuti preferensi provider dan dapat fallback.

Clock lirik membaca posisi playback aktual setiap frame; player dan Lyric Orbit memakai clock yang sama. Timing kata yang tidak dipercaya tidak diregangkan agar tampak presisi; fallback dapat menyorot satu baris. Timing baris saja memerlukan estimasi. KuGou KRC dapat menyediakan timing karakter. CJK/Thai diproses per karakter; Jepang dapat menampilkan furigana.

`VersaKaraokeLine` menggambar fill, scroll mengikuti baris, tap untuk seek. Metadata vokal menempatkan lead kiri, vokal kedua kanan, grup di tengah. Menu lirik berisi sumber/refetch/edit/copy, terjemahan/romanize, offset dan vocal sync.

Lyric Orbit adalah overlay Android di sekitar punch-hole, membagi teks kiri/kanan, tersembunyi di landscape dan nonaktif default. Kualitas lirik tergantung kecocokan versi lagu dan data provider. Terjemahan dapat kosong/keliru. Lihat [[08 - LiMusic]].
