# Model dan Data

Shared memakai Room untuk data lokal dan riwayat. `shared/.../settings/Settings.kt` menyimpan preferensi seperti bahasa, provider lirik, dan overlay. Urutan/enabled provider berasal dari preferensi. Riwayat dipakai Statistics/Pulse; fitur hanya dapat menghitung event yang direkam.

Provider mengubah format masing-masing ke model lirik bersama (baris/kata, timing, vokal, terjemahan, romanisasi/ruby bila tersedia). Data hilang tetap dianggap hilang, jangan mengarang timing presisi. Perubahan schema harus mempertimbangkan migrasi. Jangan simpan dump DB, lirik penuh, akun atau token di vault. Lihat [[11 - Privasi]].
