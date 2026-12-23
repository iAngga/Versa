# Arsitektur

Kotlin Multiplatform: `androidApp` adalah host dan integrasi Android; `shared` memuat model, Room, viewmodel, provider dan UI bersama. Layanan eksternal meliputi YouTube Music dan provider/integrasi yang dipilih.

Jangan mass-rename `com.metrolist.*`; jaga kompatibilitas preferensi, DB, dan updater. Perubahan lirik harus mencakup seek, pergantian lagu, offset, serta Lyric Orbit. Request jaringan perlu validasi input, timeout, batas respons dan fallback. Desktop/iOS adalah warisan Metrolist, bukan target Versa.

Lihat [[06 - Android]], [[07 - Data]], [[15 - Peta Source]].

## Lapisan dan tanggung jawab

UI mengamati state dari viewmodel dan mengirim intent/aksi; viewmodel mengatur alur domain dan mengambil data dari repository/provider; database mengelola data lokal; API/provider melakukan operasi jaringan. Android khusus menangani lifecycle/service/permission, share sheet, dan kemampuan OS. Shared menghindari ketergantungan pada API Android untuk perilaku lintas target.

## Dampak perubahan

Perubahan player harus mempertimbangkan service playback dan notifikasi/widget, bukan UI saja. Perubahan provider harus mencakup parser, model, daftar sumber/preferensi, fallback, dan UI sumber. Perubahan preference perlu nilai default aman dan kompatibilitas data pengguna. Perubahan database perlu migration path. Perubahan ikon perlu mapping `MetrolistIconsFilled/Outlined/Rounded` yang sesuai.

Repositori masih membawa kode upstream dan banyak internal `com.metrolist.*`; cari implementasi aktual melalui [[15 - Peta Source]]. Hindari asumsi bahwa semua folder lama masih dipakai oleh Versa.

## Stack

README dan build scripts menunjukkan Kotlin, Jetpack Compose, Compose Multiplatform, Media3/ExoPlayer, Room, Koin, Kotlin Serialization, coroutines, Gradle/KSP. Exact dependency versions berada di `gradle/libs.versions.toml` dan perubahan harus mengikuti catalog (hindari hard-coded version yang menduplikasi). Kode common dipakai shared UI/domain; Android source set menyediakan OS-specific media, file, lifecycle dan share. `expect/actual` digunakan untuk operasi yang tidak bisa dilakukan common (contoh inflater KRC di platform).

## Alur dependency konseptual

```mermaid
flowchart TD
  UI[Compose UI: Android host + shared UI] --> VM[ViewModels / state]
  VM --> REPO[Repository dan use cases]
  REPO --> DB[Room DAO / local storage]
  REPO --> API[YouTube, lirik, import dan layanan eksternal]
  VM --> PLAY[Playback state/controller]
  PLAY --> SERVICE[Android playback service dan OS media]
  PLAY --> BRIDGE[Shared state bridge: Lyric Orbit, widgets, integrations]
```

Diagram menggambarkan batas tanggung jawab, bukan satu call graph untuk semua halaman. Ada modul yang masih memakai dependency upstream langsung; ikuti call sites konkret.
