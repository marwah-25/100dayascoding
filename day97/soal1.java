import java.util.Scanner;

public class day97soal1 {
    static void hitungMundur(int angka) {
        if (angka <= 0) {
            return;
        }
        System.out.println(angka);
        hitungMundur(angka - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();

        hitungMundur(angka);

        sc.close();
    }
}
