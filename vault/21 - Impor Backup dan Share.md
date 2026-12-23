# Impor, Backup, dan Share

## Playlist import

Source import ada di Android UI/service dan shared parser/importer. README menjelaskan sumber yang dituju: Spotify, Apple Music, Deezer, Tidal, Amazon Music, dan file M3U/CSV. Shared source yang terlihat meliputi Spotify, Tidal dan Amazon Music; untuk Apple/Deezer/M3U/CSV, telusuri seluruh `shared/.../playlistimport/`, `.../spotifyimport/`, `.../tidalimport/`, `.../amazonmusicimport/`, `.../deezerimport/` sebelum menyatakan detail format/fitur. `UnifiedPlaylistImporter` dan `UniversalPlaylistParser` menjadi jalur generik pada shared.

Import secara umum mencocokkan item sumber ke katalog target, dapat menyimpan match, mengelola progres, dan menangani item gagal/tidak ditemukan. UI Android punya progress card yang fold/cancel. Periksa urutan, duplicate, partial failure, cancellation dan retry. Jangan menyebut impor sebagai sinkronisasi dua arah tanpa implementasi bukti.

## Backup/restore

Shared backup domain dan Android `BackupRestoreManager`/screens mengatur ekspor, validasi dan pemulihan. Restore dapat melibatkan pending state dan restart activity. Saat mengubah format: versioning, kompatibilitas file lama, kegagalan parsial, konfirmasi overwrite, permission/storage URI, dan data sensitif perlu dipikirkan. Preferensi, audio/cache dan file cover tidak otomatis disertakan kecuali terlihat di implementation.

## Share URLs dan lyric cards

Share song `https://versa.rendiataya.my.id/s/?v=ID`; playlist `.../p/?list=ID`. GitHub Pages docs memproses handoff ke app via intent URL dan fallback web. App shell mengubah URL Versa ke intent YouTube melalui `versaLinkToYouTube`. Jangan meletakkan token atau account data pada link.

Lyric share membuat image card 3:4 dari line/block yang dipilih dan memanggil Android share sheet dengan gambar dan Versa link. Jangan membuat contoh kartu memakai lirik lagu nyata tanpa izin; source rendering ada di area `androidApp/share`/lyrics share.

## Alur yang perlu diverifikasi

URL scheme/domain, file extension, parser dispatch, backend availability, rate limits dan match scoring dapat berubah. Baca provider spesifik dan UI state. Dokumentasi ini menyatakan sumber yang diketahui dari README dan inventory, bukan contract dari semua layanan.

## Catatan cakupan fitur import

Versi UI dan format file dapat berbeda lintas provider. Root README menjadi ringkasan produk yang menyebut Spotify/Apple Music/Deezer/Tidal/Amazon Music/M3U/CSV; implementation modules di shared juga mencakup importer generik, Tidal, Amazon Music, Deezer dan Spotify, sedangkan source Apple/M3U/CSV bisa berada pada parser generik atau adapter lain. Rincian per source perlu diaudit sebelum mengubah daftar dukungan publik.
