import java.util.Scanner;

public class day96soal1 {
    public static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi: ");
        int sisi = m.nextInt();

        int luas = hitungLuas(sisi);

        System.out.println("\n===== LUAS PERSEGI =====");
        System.out.println("Panjang Sisi: " + sisi + " cm");
        System.out.println("Luas Persegi: " + luas + " cm2");

        m.close();
    }
}
