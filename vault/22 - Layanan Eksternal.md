# Layanan Eksternal dan Integrasi

## YouTube Music / InnerTube

Katalog dan playback bergantung pada implementasi InnerTube/YouTube Music upstream dan kemungkinan sign-in/session. Token, cookies, visitor data dan account identifiers bersifat sensitif. Jangan meminta owner menyalinnya ke chat/dokumen. Perubahan client/stream perlu memeriksa API wrapper, client selection, token health, region, rate limits dan playback errors.

## Lyrics

Versa menghubungi provider lirik yang diaktifkan serta dapat memakai service terpisah untuk translation/romanization/AI. Data request berbeda per adapter. Baca kode provider dan UI setting sebelum menjelaskan data flow. LiMusic khususnya dijelaskan di [[08 - LiMusic]]. Keyless translation bukan berarti privasi-nya sama dengan local processing.

## Integrations

Source mengandung `discord`, `scrobble`, device connect, cast, Listen Together, Spotify import dan provider lain. Produk menyebut Discord, Last.fm dan ListenBrainz. Integrasi bisa mengirim scrobble atau metadata media; account/auth dan disconnect harus ditelusuri per layanan. Jangan membuat klaim privacy universal.

## Listen Together

Kode protocol terpisah di `listenTogetherProto`, shared UI/state di `shared/.../listentogether`, Android wrapper/screens di androidApp. Room/lobby sync dan queue adalah domain utama; chat tidak termasuk fitur yang tercatat. Server/link masih disebut sebagai upstream dependency di project notes dan perlu audit.

## Sentry/updater/third-party

Gradle config punya optional Sentry auth token dari environment; jangan pernah keluarkan atau simpan nilainya. App updater membaca GitHub release; build variants dapat mengubah updater enablement (misalnya variant `izzy`). Third-party API keys/URLs perlu diperiksa sebelum menyebutnya private atau official.

## Keamanan integrasi

Untuk fitur baru: least privilege; validate identifiers; timeout/size caps; jangan log secret/lyrics full; explicit failure state; review Android permissions; hindari endpoint/key hard-coded rahasia; sertakan attribution sesuai lisensi. Lihat [[11 - Privasi]].
