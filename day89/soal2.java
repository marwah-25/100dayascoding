public class day89soal2 {
    public static double hitungRataRata(double nilai1, double nilai2, double nilai3) {
        double rataRata = (nilai1 + nilai2 + nilai3) / 3;
        return rataRata;
    }

    public static void main(String[] args) {
        double rata = hitungRataRata(80, 90, 100);
        System.out.println("Nilai rata-rata: " + rata);
    }
}
