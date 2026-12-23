# Data dan Preferensi

## Penyimpanan bersama

`shared/.../db/MusicDatabase.kt` menggabungkan entities/DAOs; migrasi berada di `DatabaseMigrations.kt` dan helper sekitarnya. Domain DB mencakup songs/albums/artists, playlist + mapping, events/history/stats, lyrics, cached audio/offline state, search/recognition, podcasts/progress, imports/matches, playlist sync, uploads/remote sync, exclusions dan speed dial. Daftar entity bukan daftar seluruh kolom/schema; buka source dan migration JSON bila perlu detail.

Room adalah penyimpanan struktural lokal. Preferences `Settings` merupakan lapisan terpisah untuk opsi/key-value. File artwork/custom cover dan audio dapat disimpan di file storage, bukan kolom DB. Jangan mengasumsikan semua library disimpan di server atau dibackup dengan cara sama.

## Migrasi dan integritas

Database version ditetapkan pada annotation `@Database` di MusicDatabase. Perubahan entity menuntut migration dan schema validation. Proyek menghasilkan historical schema helper untuk migration test. Hindari destructive migration kecuali eksplisit kebijakan project. Perhatikan restore lama, foreign keys, playlist-song order dan index/cache.

## Kelompok preference

- Identitas/account/session serta account context.
- Region/content language, filters explicit/video/podcast/durasi.
- Appearance, theme/color/font/app icon/density/layout/navigation.
- Player controls, queue, shuffle/repeat, audio quality, volume, speed, gapless/crossfade, sleep timer.
- Lyrics provider order/enabled, word timing preference, global offset, display/translation/romanization/vocal sync.
- Cast/Android Auto, download/storage, backup/restore, integrations, notification.
- Debug/diagnostics/benchmark and updater options.

Nama dan default persis harus dibaca `shared/.../settings/Settings.kt`; halaman UI registry menentukan mana yang user-facing. Jangan menyalin nilai session/cookie/token ke catatan. Setting perubahan harus backward compatible untuk key lama/CSV provider legacy.

## Statistik

HistoryDao serta helper stats mengagregasi play events untuk chart, kalender, Pulse dan Statistics. Interpretasi tanggal/timezone/range dan exclusion perlu dipertahankan. Jika menambah metrik baru, pastikan event direkam dan migration/performance benar. Lihat [[12 - Kualitas]].
