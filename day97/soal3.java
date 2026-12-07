import java.util.Scanner;

public class day97soal3 {
    static int jumlahkanAngka(int angka) {
        if (angka <= 0) {
            return 0;
        }
        return angka + jumlahkanAngka(angka - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();

        int hasil = jumlahkanAngka(angka);
        System.out.println("Hasil penjumlahan = " + hasil);

        sc.close();
    }
}
