import java.util.Scanner;

public class day93soal3 {
    public static void cetakNilai(String nama, int nilaiTugas, int nilaiUts, int nilaiUas) {
        System.out.println("===== NILAI MAHASISWA =====");
        System.out.println("Nama : " + nama);
        System.out.println("Nilai Tugas : " + nilaiTugas);
        System.out.println("Nilai UTS : " + nilaiUts);
        System.out.println("Nilai UAS : " + nilaiUas);
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = m.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        int nilaiTugas = m.nextInt();

        System.out.print("Masukkan nilai UTS: ");
        int nilaiUts = m.nextInt();

        System.out.print("Masukkan nilai UAS: ");
        int nilaiUas = m.nextInt();

        cetakNilai(nama, nilaiTugas, nilaiUts, nilaiUas);

        m.close();
    }
}

