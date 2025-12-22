# Rekursif
Praktikum daspro jobsheet 14 (Fungsi Rekursif) - Nabila Ardianti Lunetta - 18 - SIB 1E

PERCOBAAN 1
1. Fungsi rekursif adalah sebuah fungsi yang di dalam prosesnya memanggil dirinya sendiri
2. Sama
Fungsi faktorialRekursif() bekerja dengan cara menyuruh dirinya sendiri untuk mengerjakan sisa perhitungan. Jika angkanya belum 0, fungsi akan mengalikan angka tersebut lalu memanggil dirinya lagi dengan angka yang lebih kecil. Proses ini berjalan sampai angkanya menjadi 0, karena saat itu fungsi sudah tahu jawabannya, yaitu 1. Setelah itu, hasil perkalian dikembalikan sedikit demi sedikit sampai ke pemanggilan awal
Fungsi faktorialIteratif() bekerja secara langsung menggunakan perulangan. Program mengalikan angka dari nilai n sampai 1 secara berurutan dalam satu proses tanpa memanggil fungsi lain. Selama perulangan berjalan, hasil perkalian disimpan, dan setelah selesai, hasil tersebut langsung dikembalikan

PERCOBAAN 2
1. Pemanggilan fungsi rekursif hitungPangkat() akan terus dijalankan selama nilai pangkat (y) belum sama dengan 0. Setiap kali fungsi dipanggil, nilai pangkat akan dikurangi satu (y - 1). Ketika y = 0, fungsi tidak lagi memanggil dirinya sendiri dan langsung mengembalikan nilai 1 sebagai kondisi berhenti (base case). Setelah itu, proses pemanggilan fungsi berhenti dan hasil perhitungan akan dikembalikan secara bertahap hingga kembali ke fungsi main
2. 