import java.util.Scanner;

public class day93soal1 {
    public static void cetakBiodata(String nama, int umur, String alamat) {
        System.out.println("===== BIODATA =====");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Alamat: " + alamat);
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = m.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = m.nextInt();
        m.nextLine();

        System.out.print("Masukkan alamat: ");
        String alamat = m.nextLine();

        cetakBiodata(nama, umur, alamat);

        m.close();
    }
}
