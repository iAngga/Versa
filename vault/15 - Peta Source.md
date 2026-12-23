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

## Peta direktori shared

| Direktori | Isi/tanggung jawab umum |
|---|---|
| `api/` | API wrappers, lyrics providers/parser/translation/romanizer, network-facing adapters |
| `auth/` | State dan logika autentikasi bersama |
| `backup/` | Data/formats untuk backup restore |
| `cast/` | Abstraksi casting bersama |
| `crash/` | Crash/log related shared models/UI |
| `db/` | Room entities, DAOs, migrations, history queries |
| `deviceconnect/` | Device connection protocol/state |
| `discord/` | Rich presence/integration state and payload |
| `equalizer/` | Equalizer models/logic |
| `listentogether/` | Lobby/room/session protocol integration |
| `model/` | Domain models, enums, lyrics and playback/catalog types |
| `network/` | Shared client/network helpers |
| `playback/` | Player state, queue/clock and playback coordination |
| `playlist/`, `playlistimport/` | Playlist models and source import/matching |
| `recognition/` | Song recognition domain |
| `repository/` | Orchestration between UI, database and API, including LyricsRepository |
| `scrobble/` | Scrobble domain/clients |
| `settings/` | Settings registry, keys/defaults and preference access |
| `state/` | Shared app/player bridge and observable global state |
| `storage/` | Platform/storage helpers and file persistence |
| `update/` | Version/release data for updater |
| `utils/` | Common helpers |
| `viewmodels/` | Shared state holders / screen use cases |
| `youtube/` | YouTube clients, browse/search, playback stream and platform clients |
| `ui/` | Compose screens/components/theme/navigation/player |

## Peta direktori Android

`androidApp` memiliki `backup`, `cast`, `deviceconnect`, `di`, `onboarding`, `playback`, `playlistimport`, `quicksettings`, `recognition`, `scrobble`, `share`, `spotifyimport`, `update`, `utils`, `viewmodels`, `widget`, serta `ui`. Ini menegaskan bahwa UI Android tidak seluruhnya berada pada `ui/screens/Versa*.kt`; beberapa pengalaman Versa memakai screen shared atau wrapper Android.

## Modul dan platform

Gradle mengikutsertakan `:shared`, `:listenTogetherProto`, `:opusDecoder`, `:androidApp`, `:desktopApp`. Repo juga mempunyai `iosApp/` sebagai host/platform project dan source sets `iosMain` dalam shared. Fitur lintas platform sebaiknya diikuti dari commonMain → platform source set/host; platform yang tidak menjadi target produk owner tetap tidak perlu dijanjikan dukungannya.

## Peta file inti (path lengkap)

| Path relatif | Gunanya |
|---|---|
| `settings.gradle.kts` | Gradle modules, plugin repositories dan includeBuild option |
| `gradle.properties` | Project versions/properties termasuk `appVersion` |
| `gradle/libs.versions.toml` | Version catalog plugin/dependency |
| `androidApp/build.gradle.kts` | Android app id, SDK, variants, signing, dependency dan packaging |
| `shared/build.gradle.kts` | KMP targets/source sets/dependency dan generation tasks |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/MetrolistApp.kt` | Android app shell/navigation/incoming Versa links |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/HomeScreen.kt` | Home Compose host |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaHomeHero.kt` | Hero Versa |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaYouScreen.kt` | Versa Profile host |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaPulse.kt` | Versa Pulse UI |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaPlaylist.kt` | Playlist Versa UI |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaCoverSheet.kt` | Playlist custom-cover flow |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/VersaImportProgressCard.kt` | Import progress UI |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/settings/VersaStats.kt` | Statistics UI |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/settings/VersaIntegrationsHub.kt` | Integrations hub |
| `androidApp/src/main/kotlin/com/metrolist/android/ui/screens/settings/VersaAbout.kt` | About Versa |
| `androidApp/src/main/kotlin/com/metrolist/android/playback/FloatingLyricsService.kt` | Lyric Orbit Android service |
| `androidApp/src/main/kotlin/com/metrolist/android/update/AppUpdateManager.kt` | GitHub release updater |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/player/VersaPlayerParts.kt` | Shared player/lirik/clock components |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/player/PlayerScreen.kt` | Player host and lyrics menu |
| `shared/src/commonMain/kotlin/com/metrolist/shared/repository/LyricsRepository.kt` | Search/cache/order/user-selected lyrics orchestration |
| `shared/src/commonMain/kotlin/com/metrolist/shared/model/Lyrics.kt` | Canonical lyrics and timing models |
| `shared/src/commonMain/kotlin/com/metrolist/shared/model/Models.kt` | Shared enums/models, including provider list |
| `shared/src/commonMain/kotlin/com/metrolist/shared/api/lyrics/` | Provider adapters, parsing, translate, retime, romanize |
| `shared/src/commonMain/kotlin/com/metrolist/shared/api/lyrics/LimusicLyricsProvider.kt` | LiMusic adapter |
| `shared/src/commonMain/kotlin/com/metrolist/shared/api/lyrics/KrcDecoder.kt` | KuGou KRC decode and timing parser |
| `shared/src/commonMain/kotlin/com/metrolist/shared/viewmodels/PlayerViewModel.kt` | Playback + lyric loading/view state |
| `shared/src/commonMain/kotlin/com/metrolist/shared/state/FloatingLyricsBridge.kt` | Shared-to-Android Lyric Orbit data bridge |
| `shared/src/commonMain/kotlin/com/metrolist/shared/db/MusicDatabase.kt` | Room database/entities/DAOs registration/version |
| `shared/src/commonMain/kotlin/com/metrolist/shared/db/DatabaseMigrations.kt` | Schema migration declarations |
| `shared/src/commonMain/kotlin/com/metrolist/shared/db/daos/HistoryDao.kt` | History/statistics queries |
| `shared/src/commonMain/kotlin/com/metrolist/shared/settings/Settings.kt` | Preference properties/defaults |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/VersaText.kt` | Bilingual helper `vt` |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/icons/VersaLineIcons.kt` | Versa line icons |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/menu/VersaMediaMenu.kt` | Versa song/album menu |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/equalizer/MetroEqScreen.kt` | Versa Prism UI |
| `shared/src/commonMain/kotlin/com/metrolist/shared/ui/listentogether/ListenTogetherScreen.kt` | Listen Together shared UI |
| `shared/src/commonMain/kotlin/com/metrolist/shared/update/VersaRelease.kt` | Updater repository constant/data |

File paths can move. Confirm with `rg --files` before relying on an old location.
