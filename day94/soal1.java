import java.util.Scanner;

public class day94soal1 {
    public static void cekHasilUjian(String nama, int nilai) {
        System.out.println("===== HASIL UJIAN =====");
        System.out.println("Nama: " + nama);
        System.out.println("Nilai : " + nilai);
        if (nilai >= 75) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Tidak Lulus");
        }
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = m.nextLine();

        System.out.print("Masukkan nilai ujian: ");
        int nilai = m.nextInt();

        cekHasilUjian(nama, nilai);

        m.close();
    }
    
}
