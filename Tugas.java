import java.util.Scanner;

public class Tugas {

    static int[] data;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung : ");
        int n = sc.nextInt();

        data = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            System.out.print("Masukkan angka ke-" + (i + 1) + " : ");
            data[i] = sc.nextInt();
        }

        int totalIteratif = hitungIteratif(n);
        System.out.println("Total (Iteratif) : " + totalIteratif);

        int totalRekursif = hitungRekursif(n);
        System.out.println("Total (Rekursif) : " + totalRekursif);
    }

    // FUNGSI ITERATIF
    static int hitungIteratif(int n) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += data[i];
        }
        return total;
    }

    // FUNGSI REKURSIF
    static int hitungRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return data[n - 1] + hitungRekursif(n - 1);
        }
    }
}
