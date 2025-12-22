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

PERCOBAAN 3
1. Base case adalah bagian program yang membuat rekursi berhenti. Jika lama investasi sudah 0 tahun, maka fungsi tidak memanggil dirinya lagi, langsung mengembalikan nilai saldo. kode pemrograman :
if (tahun == 0) {
    return (saldo);
}
Recursion call adalah bagian fungsi memanggil dirinya sendiri. Jika tahun masih lebih dari 0, fungsi akan memanggil hitungLaba() lagi, dan tahun dikurangi 1 setiap pemanggilan. kode premrograman : 
    return (1.11 * hitungLaba(saldo, tahun-1));

2. FASE EKSPANSI (memanggil dirinya sendiri sampai mencapai base case)

hitungLaba(100000, 3)
= 1.11 × hitungLaba(100000, 2)

hitungLaba(100000, 2)
= 1.11 × hitungLaba(100000, 1)

hitungLaba(100000, 1)
= 1.11 × hitungLaba(100000, 0)

hitungLaba(100000, 0)
= 100000  ← base case (berhenti)

FASE SUBTITUSI (nilai dihitung dari bawah ke atas)
hitungLaba(100000, 0) = 100000

hitungLaba(100000, 1)
= 1.11 × 100000
= 111000

hitungLaba(100000, 2)
= 1.11 × 111000
= 123210

hitungLaba(100000, 3)
= 1.11 × 123210
= 136763.1

Hasil akhir : 
Saldo setelah 3 tahun = 136763.1