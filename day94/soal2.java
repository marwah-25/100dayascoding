import java.util.Scanner;

public class day94soal2 {
public static void cekKategoriUsia(String nama, int umur) {
        String kategori;
        if (umur < 13) {
            kategori = "Anak-anak";
        } else if (umur <= 17) {
            kategori = "Remaja";
        } else if (umur <= 59) {
            kategori = "Dewasa";
        } else {
            kategori = "Lansia";
        }

        System.out.println("===== KATEGORI USIA =====");
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
        System.out.println("Kategori: " + kategori);
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = m.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = m.nextInt();

        cekKategoriUsia(nama, umur);

        m.close();
}
    
}
