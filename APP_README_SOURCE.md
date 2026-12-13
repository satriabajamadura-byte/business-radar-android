# Business Radar Mobile v1.1 — Data Saver Prototype

## Cara mencoba dari Android
1. Unduh ZIP dan ekstrak dengan aplikasi File Manager.
2. Buka `index.html` menggunakan Chrome untuk pratinjau.
3. Coba menu Pengaturan Data: interval berita/tren, mode hemat data, notifikasi prioritas, dan simpan artikel offline.
4. Catatan peluang dan preferensi disimpan secara lokal di browser perangkat.

## Penting
- Ini prototipe front-end, belum layanan berita/tren live.
- Pilihan interval saat ini menyimpan preferensi; belum menjalankan sinkronisasi terjadwal.
- Notifikasi push belum aktif.
- PWA penuh membutuhkan hosting HTTPS agar manifest dan service worker berfungsi dengan benar.
- Untuk pembaruan otomatis diperlukan backend terjadwal, sumber data yang sah, database, API, dan layanan push.
- Jangan memasukkan API key rahasia ke HTML publik.

## Rencana backend hemat data
- Backend mengambil data secara terjadwal, bukan setiap kali pengguna membuka aplikasi.
- Normalisasi dan deduplikasi artikel di server.
- Kirim ringkasan teks dan metadata terlebih dahulu; gambar hanya saat diminta.
- Gunakan ETag/Last-Modified, kompresi gzip/Brotli, pagination, dan cache.
- Kirim push notification hanya untuk sinyal prioritas tinggi.
- Simpan timestamp sumber dan waktu pembaruan terakhir.
