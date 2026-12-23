# Glosarium

| Istilah | Arti |
|---|---|
| InnerTube | Protokol/API family yang dipakai integrasi YouTube/YouTube Music upstream. |
| MLX | Format perantara dokumen lirik yang dipakai parser/provider Versa. |
| LRC | Format teks lirik bertiming per baris. |
| KRC | Format lirik KuGou dengan timestamp unit yang lebih granular; decoder khusus ada di source. |
| Line-synced | Timestamp melekat ke satu baris, bukan setiap kata. |
| Word-synced | Setiap kata/frasa memiliki start/end time. |
| Provider | Adapter pencari lirik; provider capability tidak menjamin timing ada untuk tiap lagu. |
| Fallback | Sumber yang dicoba setelah prioritas sebelumnya tidak memberi hasil layak. |
| Lyric Orbit | Overlay lirik di sekitar kamera depan pada Android. |
| Versa Pulse | Recap listening bulanan berupa story cards. |
| Versa Prism | UI equalizer Versa. |
| Agent | Label/identitas penyanyi yang melekat ke baris lirik, misalnya lead/group. |
| Background vocal | Vokal latar yang ditandai terpisah dari teks lead. |
| Ruby/furigana | Panduan bacaan kecil di atas bagian teks Jepang/kanji. |
| Negative cache | Cache bahwa pencarian tidak menemukan hasil, dengan masa kedaluwarsa. |
| Application ID | Identitas package Android; Versa production `com.versa.music`. |
| versionName | Versi tampilan (2.1.3); GitHub tag memakai prefix `v`. |
| versionCode | Nomor integer internal Android yang harus naik untuk update. |
| APK | Paket instalasi Android; rilis bernama `Versa-X.Y.Z.apk`. |
| Room | Abstraksi database lokal Android/KMP yang dipakai proyek. |
| ViewModel | Penghubung state UI dengan domain/repository dalam arsitektur Compose. |
| MPP/KMP | Kotlin Multiplatform; shared code digunakan lintas source set/target. |
