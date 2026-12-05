import java.util.Scanner;

public class day95soal1 {
    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }

    public static int kali(int a, int b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = m.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = m.nextInt();

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Penjumlahan : " + tambah(angka1, angka2));
        System.out.println("Pengurangan : " + kurang(angka1, angka2));
        System.out.println("Perkalian   : " + kali(angka1, angka2));
        if (angka2 != 0) {
            System.out.println("Pembagian   : " + bagi(angka1, angka2));
        } else {
            System.out.println("Pembagian   : Tidak dapat dibagi dengan nol");
        }

        m.close();
    }
}
