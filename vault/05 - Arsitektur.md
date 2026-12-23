# Arsitektur

Kotlin Multiplatform: `androidApp` adalah host dan integrasi Android; `shared` memuat model, Room, viewmodel, provider dan UI bersama. Layanan eksternal meliputi YouTube Music dan provider/integrasi yang dipilih.

Jangan mass-rename `com.metrolist.*`; jaga kompatibilitas preferensi, DB, dan updater. Perubahan lirik harus mencakup seek, pergantian lagu, offset, serta Lyric Orbit. Request jaringan perlu validasi input, timeout, batas respons dan fallback. Desktop/iOS adalah warisan Metrolist, bukan target Versa.

Lihat [[06 - Android]], [[07 - Data]], [[15 - Peta Source]].

## Lapisan dan tanggung jawab

UI mengamati state dari viewmodel dan mengirim intent/aksi; viewmodel mengatur alur domain dan mengambil data dari repository/provider; database mengelola data lokal; API/provider melakukan operasi jaringan. Android khusus menangani lifecycle/service/permission, share sheet, dan kemampuan OS. Shared menghindari ketergantungan pada API Android untuk perilaku lintas target.

## Dampak perubahan

Perubahan player harus mempertimbangkan service playback dan notifikasi/widget, bukan UI saja. Perubahan provider harus mencakup parser, model, daftar sumber/preferensi, fallback, dan UI sumber. Perubahan preference perlu nilai default aman dan kompatibilitas data pengguna. Perubahan database perlu migration path. Perubahan ikon perlu mapping `MetrolistIconsFilled/Outlined/Rounded` yang sesuai.

Repositori masih membawa kode upstream dan banyak internal `com.metrolist.*`; cari implementasi aktual melalui [[15 - Peta Source]]. Hindari asumsi bahwa semua folder lama masih dipakai oleh Versa.
