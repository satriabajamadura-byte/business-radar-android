# Business Radar — paket pembuat APK Android

Paket ini membungkus prototipe Business Radar versi mobile menjadi aplikasi Android sederhana (WebView) dan menyediakan workflow GitHub Actions untuk menghasilkan APK debug.

## Cara mendapatkan APK hanya dengan HP Android
1. Buat akun atau masuk ke GitHub melalui Chrome.
2. Buat repository baru bernama `BusinessRadar`.
3. Unggah seluruh isi folder ZIP ini ke repository (jangan unggah folder luarnya saja).
4. Buka tab **Actions** pada repository dan izinkan workflow berjalan jika diminta.
5. Pilih workflow **Build Business Radar APK**, lalu tekan **Run workflow**.
6. Setelah selesai dengan status hijau, buka hasil run dan unduh **BusinessRadar-debug-apk** pada bagian Artifacts.
7. Ekstrak ZIP hasil Actions, lalu buka `app-debug.apk` di HP. Android mungkin meminta izin **Install unknown apps** untuk aplikasi/browser yang digunakan.

## Catatan penting
- Ini APK debug untuk uji coba pribadi, belum APK rilis Play Store.
- Versi ini menyimpan beberapa pengaturan/catatan di perangkat. Feed berita dan tren langsung, pemindaian otomatis global, prediksi durasi tren, serta notifikasi push belum aktif karena server dan sumber data belum dihubungkan.
- Jangan menganggap skor peluang sebagai probabilitas sukses. Penilaian awal adalah indikator penyaringan, bukan jaminan hasil bisnis.
- Jangan masukkan API key rahasia ke file aplikasi atau repository publik.
