# Playback dan Audio

## Struktur

Domain playback ada di `shared/.../playback/` dan Android host `androidApp/.../playback/`. `PlaybackViewModel` dan shared viewmodels menjembatani UI dengan playback state; native service/player mengelola audio di latar belakang. Jangan menganggap Compose screen adalah lifecycle playback. Cek service/controller dan route event saat menelusuri bug.

## Alur umum

1. User memilih item dari search, shelf, library, playlist, link atau import.
2. Aksi playback mengubah queue/active item dan menyiapkan stream melalui resolver YouTube atau local source.
3. Player mengeluarkan metadata, state playback, duration, position, error dan PCM/audio output ke bagian UI/fitur terkait.
4. UI mini/full player, notification, widget/cast/Auto dan lyrics mengamati state melalui integrasi masing-masing.
5. Event playback dapat direkam dalam history; scrobble dan statistics menggunakan jejak itu sesuai konfigurasi.

Flow aktual memiliki lebih banyak state (stream resolver/token/client/retry/error); baca `shared/.../youtube/playback/` dan `shared/.../playback/` sebelum mengubahnya. Repo punya playback event log, client health tracking, bandwidth/resource handling, offline/local media dan benchmark/diagnostic code. Jangan menafsirkan log diagnostic sebagai telemetry publik tanpa memeriksa target dan build variant.

## Queue dan kontrol

State mencakup play/pause, seek, next/previous, shuffle, repeat, persistent queue, speed/pitch/varispeed, volume, sleep timer, crossfade/gapless, skip silence, skip sponsor block dan error recovery options. Nama preference berada di `Settings.kt`; implementasinya berada di playback/service/controller. Sebagian opsi upstream dapat berubah menurut player backend/platform.

## Audio enhancement dan output

Versa Prism adalah antarmuka equalizer, dengan profile, enable state dan gain/audio boost. Android audio output memiliki batas perangkat dan API OS. Jangan menyamakan keberadaan preference EQ dengan efek yang bekerja pada semua endpoint audio.

## Offline, casting, mobil, dan widgets

Offline media/download, format/cache, cast, Android Auto, media notification serta home widgets memiliki receiver/service/model terpisah. Widget package dalam source meliputi music, playlist, turntable dan recognition. README menyebut background playback dan downloads; tampilan widget/notification diketahui masih banyak gaya upstream. Pastikan ownership/lifecycle dan permission sebelum mengedit.

## Diagnostik

Untuk bug putus/stream pilih: event playback, stream resolver, auth/token/client, cache/offline, OS audio focus/network. Jangan meminta atau menaruh token/cookie pengguna di issue. Follow [[11 - Privasi]].
