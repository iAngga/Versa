# UI Android dan Navigasi

## Pembagian UI

Sebagian besar UI Compose shared ada di `shared/.../ui`; screen host, Android services, dialog/share intent dan UI Versa khusus Android berada di `androidApp`. `MetrolistApp.kt` menjadi app shell/nav integration menurut owner guide. Shared `Screen`/navigation dan screen content menangani banyak halaman upstream. Jangan mengedit implementasi bersama tanpa memeriksa platform expect/actual.

## Versa layer

`VersaHomeHero`, Versa media screens, Profile (`VersaYouScreen`), Pulse, custom playlist/cover, import progress, error state, VersaAbout, VersaStats dan Integrations hub menambah identitas Versa. Player/lirik dan menu berada di shared. Ikon line Versa dipetakan sentral ke MetrolistIcons. Settings bisa terdiri dari registry shared ditambah halaman Android; satu label tidak selalu menunjukkan entry point penuh.

## Status states

Tiap screen dapat memiliki loading, skeleton, empty, error, signed-out, partial-content dan success. Pertahankan retry dan back behavior upstream saat styling. Gunakan `vt` untuk teks Versa baru; teks upstream mungkin masih `stringResource`. Ikuti font, palette, glass, icon dan motion dari [[04 - Desain]].

## Navigasi dan back stack

Player/Prism dan sheet dapat diakses dari Profile/menu; back harus kembali ke konteks sebelumnya (contoh Prism dari Profile kembali ke Profile). Deep links/share URLs masuk app shell melalui converter. Jangan memaksa semua flows kembali ke Home.

## Overlay dan permissions

Lyric Orbit berjalan lintas layar menggunakan service/bridge; screen composable bukan host lifecycle-nya. Periksa permission overlay, enabled setting, orientation changes, service cleanup, app switching dan update. Share card mengekspor melalui system share UI. Uji typography Indonesia, landscape/tablet/window sizes dan touch target.
