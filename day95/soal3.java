import java.util.Scanner;

public class day95soal3 {
    public static double hitungRataRata(double nilaiTugas, double nilaiUts, double nilaiUas) {
        return (nilaiTugas + nilaiUts + nilaiUas) / 3;
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = m.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        double nilaiTugas = m.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double nilaiUts = m.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double nilaiUas = m.nextDouble();

        double rataRata = hitungRataRata(nilaiTugas, nilaiUts, nilaiUas);

        System.out.println("\n===== HASIL NILAI MAHASISWA =====");
        System.out.println("Nama       : " + nama);
        System.out.println("Nilai Tugas: " + nilaiTugas);
        System.out.println("Nilai UTS  : " + nilaiUts);
        System.out.println("Nilai UAS  : " + nilaiUas);
        System.out.println("Rata-rata  : " + rataRata);

        m.close();
    }
}
