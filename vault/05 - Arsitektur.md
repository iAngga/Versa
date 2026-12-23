# Arsitektur

Kotlin Multiplatform: `androidApp` adalah host dan integrasi Android; `shared` memuat model, Room, viewmodel, provider dan UI bersama. Layanan eksternal meliputi YouTube Music dan provider/integrasi yang dipilih.

Jangan mass-rename `com.metrolist.*`; jaga kompatibilitas preferensi, DB, dan updater. Perubahan lirik harus mencakup seek, pergantian lagu, offset, serta Lyric Orbit. Request jaringan perlu validasi input, timeout, batas respons dan fallback. Desktop/iOS adalah warisan Metrolist, bukan target Versa.

Lihat [[06 - Android]], [[07 - Data]], [[15 - Peta Source]].
