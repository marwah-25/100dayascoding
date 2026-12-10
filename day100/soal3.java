import java.util.Scanner;

public class day100soal3 {
    double hitungRataRata(double nilai1, double nilai2, double nilai3) {
        return (nilai1 + nilai2 + nilai3) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        day100soal3 objek = new day100soal3();

        System.out.print("Masukkan nilai 1: ");
        double nilai1 = sc.nextDouble();

        System.out.print("Masukkan nilai 2: ");
        double nilai2 = sc.nextDouble();

        System.out.print("Masukkan nilai 3: ");
        double nilai3 = sc.nextDouble();

        double rataRata = objek.hitungRataRata(nilai1, nilai2, nilai3);
        System.out.println("Rata-rata nilai = " + rataRata);

        sc.close();
    }
    
}
