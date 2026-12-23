# Peta Source Code

Path relatif ke root; `com.metrolist` adalah nama internal warisan.

| Lokasi | Fungsi |
|---|---|
| `androidApp/.../ui/MetrolistApp.kt` | Shell/navigasi |
| `androidApp/.../ui/screens/Versa*.kt` | Layar Versa |
| `androidApp/.../ui/screens/settings/` | Settings/About/Stats/Integrations |
| `androidApp/.../playback/FloatingLyricsService.kt` | Lyric Orbit |
| `androidApp/.../playlistimport/` | Import playlist |
| `androidApp/.../spotifyimport/` | Spotify picker |
| `androidApp/.../update/AppUpdateManager.kt` | Updater |
| `shared/.../ui/player/VersaPlayerParts.kt` | Player/karaoke |
| `shared/.../ui/player/PlayerScreen.kt` | Player/menu lirik |
| `shared/.../api/lyrics/` | Parser/provider, termasuk LiMusic |
| `shared/.../viewmodels/PlayerViewModel.kt` | Playback/pemuatan lirik |
| `shared/.../state/FloatingLyricsBridge.kt` | Bridge Lyric Orbit |
| `shared/.../ui/icons/VersaLineIcons.kt` | Ikon |
| `shared/.../ui/equalizer/MetroEqScreen.kt` | Versa Prism |
| `shared/.../settings/Settings.kt` | Preferensi |
| `shared/.../db/daos/HistoryDao.kt` | Query statistik |
| `shared/.../update/VersaRelease.kt` | Repo updater |

Docs rilis: `docs/release/vX.Y.Z/NOTES.md`; share pages `docs/s/`, `docs/p/`, `docs/index.html`.

## Cara menelusuri fitur

Mulai dari entry point layar atau `Screen` di app shell. Ikuti composable ke viewmodel, lalu repository/DAO/provider. Untuk flow yang berlanjut di latar belakang, cari service, receiver, worker atau playback controller. Untuk setting, cari definisi preference, pembacaan UI, dan efek runtime; mengubah label saja belum tentu mengubah perilaku.

Pola pencarian yang berguna: `rg -n "NamaFitur|PreferenceKey" androidApp shared`. Nama pada tabel ini adalah pintasan awal dan direktori `...` disingkat; cari file sebenarnya sebelum mengedit.

Dokumentasikan perubahan source map bila modul/file penting berpindah. Jangan mengasumsikan semua kelas bernama `Versa` hanya berada di Android; banyak UI pemain berada di `shared`.
