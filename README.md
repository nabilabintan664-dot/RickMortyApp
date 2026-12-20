# Rick & Morty App

Aplikasi Android yang menampilkan daftar karakter Rick & Morty dari REST API publik.

API: https://rickandmortyapi.com/api/character

## Fitur
- Mengambil data dari internet dengan Retrofit
- Parsing JSON dengan kotlinx.serialization
- Tiga kondisi layar: Loading, Success, Error
- Tombol Coba Lagi saat gagal memuat data

## Arsitektur
UI → ViewModel → Repository → Retrofit → REST API

- **UI**: menampilkan state dan mengirim aksi pengguna.
- **ViewModel**: memuat data dan menentukan state layar.
- **Repository**: satu-satunya pintu ke API, mengembalikan hasil berhasil atau gagal.
- **Retrofit**: menjalankan permintaan HTTP.

## Network State
