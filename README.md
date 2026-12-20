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
sealed interface KarakterUiState {
    Loading
    Success(daftar)
    Error(pesan)
}
Tombol Coba Lagi memanggil `muat()` di ViewModel, sehingga state kembali ke Loading.

## Cara Menjalankan
1. Clone repository ini.
2. Buka di Android Studio dan tunggu Gradle Sync selesai.
3. Pastikan HP atau emulator punya koneksi internet, lalu klik Run.

## Screenshot
### Loading
![Loading](loading.jpg)
### Success
![Success](success.jpg)
### Error
![Error](error.jpg)
