import java.util.Scanner;

public class Percobaan2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bilangan yang dihitung : "); 
        int Bilangan = sc.nextInt();
        System.out.print("Pangkat : "); 
        int Pangkat = sc.nextInt();
        
        System.out.print("Deret perhitungan : ");
        int hasil = hitungPangkat(Bilangan, Pangkat);
        System.out.println(" = " + hasil);
    }

     static int hitungPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return 1;
        } else {
            System.out.print(x + "x");
            return x * hitungPangkat(x, y - 1);
        }
    }
}
