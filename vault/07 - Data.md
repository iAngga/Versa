# Model dan Data

Shared memakai Room untuk data lokal dan riwayat. `shared/.../settings/Settings.kt` menyimpan preferensi seperti bahasa, provider lirik, dan overlay. Urutan/enabled provider berasal dari preferensi. Riwayat dipakai Statistics/Pulse; fitur hanya dapat menghitung event yang direkam.

Provider mengubah format masing-masing ke model lirik bersama (baris/kata, timing, vokal, terjemahan, romanisasi/ruby bila tersedia). Data hilang tetap dianggap hilang, jangan mengarang timing presisi. Perubahan schema harus mempertimbangkan migrasi. Jangan simpan dump DB, lirik penuh, akun atau token di vault. Lihat [[11 - Privasi]].

## Backup dan retensi

Backup/restore Android memiliki alur tersendiri termasuk restart/penyelesaian restore. Sebelum mengubah model, tentukan apakah tabel termasuk backup, bagaimana versi lama dipulihkan, dan apakah nilai preference punya fallback. Riwayat dapat berukuran besar; query statistik idealnya memakai agregasi DAO daripada memuat semua event ke UI.

Jangan menganggap data yang terlihat di layar berasal dari cloud: periksa repository dan sumbernya. Sebaliknya, jangan menganggap request eksternal tidak terjadi hanya karena hasil disimpan lokal. Untuk klaim privasi, petakan input → tujuan jaringan → penyimpanan → retensi.
