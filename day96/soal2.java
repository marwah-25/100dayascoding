import java.util.Scanner;

public class day96soal2 {
    public static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan sisi persegi pertama: ");
        int sisi1 = m.nextInt();

        System.out.print("Masukkan sisi persegi kedua: ");
        int sisi2 = m.nextInt();

        int luas1 = hitungLuas(sisi1);
        int luas2 = hitungLuas(sisi2);

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Luas Persegi Pertama: " + luas1 + " cm2");
        System.out.println("Luas Persegi Kedua  : " + luas2 + " cm2");

        m.close();
    }
    
}
