# Handoff AI — Versa

## Cara memahami proyek

Versa adalah produk Android di atas repo fork Metrolist. Identitas publiknya Versa; struktur source, package internal `com.metrolist.*`, serta banyak string/fitur tetap berasal dari upstream. Jangan mass-rename. Source root repo ialah acuan perilaku; `AGENTS.md` ialah acuan instruksi kolaborasi owner. README/root release notes ialah acuan ringkasan publik/versi. Catatan vault ini adalah peta penjelas, bukan kontrak API.

## Fakta saat dokumentasi ini disusun

- Repo publik: `rendiataya/Versa`; branch kerja owner `versa-release`, push `versa-release:main` ke GitHub `main`.
- Android application ID `com.versa.music`, debug suffix `.debug`; `versionName` properti `appVersion=2.1.3`, `versionCode=6`; Android `minSdk=24`, `targetSdk=37` pada build script saat ini.
- Release yang tercatat: v2.1.3, asset `Versa-2.1.3.apk`, menambahkan LiMusic.
- Repo adalah GPL-3.0 fork Metrolist; pertahankan LICENSE dan kredit upstream di README/About.
- Modul Gradle mencakup `shared`, `listenTogetherProto`, `opusDecoder`, `androidApp`, dan `desktopApp`. Owner menyatakan fokus produk Versa adalah Android; jangan menyimpulkan modul desktop/iOS adalah target yang dikelola hanya karena ada source.
- Ada source/test source sets untuk beberapa platform. Keberadaan test tidak berarti telah dijalankan di task saat ini.

## Konflik/ketidakcocokan yang harus diingat

Dokumentasi instruksi build lama `AGENTS.md` mencantumkan JDK 21. Konfigurasi Gradle Android/shared saat ini meminta Java toolchain 25, sementara compileOptions Android menggunakan source/target 21. Verifikasi runtime dan toolchain yang diperlukan sebelum build; jangan menyalin instruksi lama secara buta. Repo mencakup banyak target yang bergantung OS; Android-only build adalah jalur rilis yang diminta owner.

Panduan `AGENTS.md` menyebut desktop/iOS warisan dan tidak dirawat untuk Versa. README aplikasi juga menjelaskan Android. Perlakukan aturan owner sebagai batas platform produk; jangan membuat janji desktop.

## Protokol kerja owner

- Balas dalam Bahasa Indonesia, singkat dan konkret kecuali owner minta detail.
- Setelah satu task selesai: commit factual English subject, lalu push branch `versa-release` ke remote `main`. Jangan menambahkan AI author/co-author atau trailer generatif.
- Owner meminta agar versi tidak dinaikkan kecuali ia menyatakan release berikutnya siap. Jangan build Android kecuali diminta/diizinkan; build lambat dan laptop RAM terbatas. Jangan mengubah source saat Gradle sedang build.
- Untuk layar baru, buat 3 opsi HTML, render PNG, kirim untuk dipilih, kemudian implementasikan pilihan owner.
- Jangan pernah membaca/menyalin/menampilkan secret. Signing gunakan konfigurasi lokal ignored.
- Jangan menempelkan lirik lagu berhak cipta ke source, docs, atau asset promo.

## Alur kerja AI berikutnya

1. Cek branch, status, dan perubahan lokal. Jangan stage `vault/.obsidian/` secara otomatis; itu adalah konfigurasi workspace Obsidian lokal kecuali owner meminta membagikannya.
2. Baca bagian AGENTS yang berlaku. Temukan call site dan tests terkait dengan `rg`, lalu baca kode alur lengkap sebelum edit.
3. Sebelum mengubah UI, periksa komponen dan pola Versa yang sudah ada. Sebelum mengubah lirik, cek model, repository/provider, parser, player clock, settings dan overlay.
4. Jangan bump versi tanpa arahan eksplisit. Jangan menjalankan build/test kecuali owner meminta (per instruksi pengembang untuk sesi ini, jangan menambah/menjalankan tes jika tidak diminta).
5. Setelah perubahan, verifikasi diff/format yang relevan, jelaskan batas validasi dengan jujur, commit lalu push sesuai alur owner.

## Status dokumentasi

Peta source dan fakta versi di catatan ini diverifikasi dari repo lokal pada sesi dokumentasi. Detail runtime layanan, hasil pengujian perangkat, serta seluruh perilaku cabang/platform tidak semuanya diverifikasi; ikuti status pada tiap halaman. Untuk tiap topik, mulai dari [[15 - Peta Source]].

## Catatan kesinambungan owner

Task terdahulu menambahkan LiMusic sebagai sumber lirik dan merilis versi 2.1.3. Owner pernah meminta versi desktop, lalu menundanya; panduan `AGENTS.md` menyatakan fokus tetap Android. Jangan mulai implementasi desktop atau menambah scope tanpa arahan terbaru.

## Prinsip menambah provider lirik

Sebelum implementasi baru, baca enum/provider preference di `model/Models.kt`, model `Lyrics.kt`, `LyricsRepository.kt`, DI/wiring dan dialog/picker. Pastikan adapter tidak menggantikan repository orchestration. Validasi identifier, cap request time/size, map format ke MLX, pertahankan source attribution, bedakan no-result dari parse/network error, dan hormati order/enabled/fallback. Periksa cache key/user-selected lyrics agar provider baru tidak mengabaikan pilihan user. Timing capability dan actual parsed timing dapat berbeda; label hasil berdasarkan data aktual.

## Prinsip menambah preference/layar

Satu preference menyentuh key/default/serialization, UI registration, runtime consumer, migration/legacy handling, dan teks EN/ID. Periksa siklus hidup/background behavior, state loading/error, navigasi kembali, dan konflik dengan preference lama. Untuk layar baru, ikuti mockup pilihan owner seperti dijelaskan `AGENTS.md`.

## Mengupdate vault setelah rilis

Sebelum mengubah halaman status, cek `gradle.properties`, Android build config, release tag/assets, dan file notes versi. Perbarui [[00 - Beranda]], [[13 - Riwayat Rilis]], [[10 - Build dan Rilis]], [[14 - Gap dan Roadmap]], lalu halaman fitur yang terpengaruh. Jangan mengubah fakta release dari asumsi berdasarkan commit saja. Jalankan validator wikilink sederhana atau pencarian seluruh wikilink agar nama catatan tidak putus.
