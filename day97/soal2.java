import java.util.Scanner;

public class day97soal2 {
    static int hitungFaktorial(int angka) {
        if (angka == 0 || angka == 1) {
            return 1;
        }
        return angka * hitungFaktorial(angka - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();

        int hasil = hitungFaktorial(angka);
        System.out.println("Hasil faktorial = " + hasil);

        sc.close();
    }
}
