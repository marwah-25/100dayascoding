public class day90soal2 {
    public static int hitungTotal(int hargaBarang, int jumlahBarang) {
        int total = hargaBarang * jumlahBarang;
        return total;
    }

    public static void main(String[] args) {
        int total1 = hitungTotal(10000, 3);
        int total2 = hitungTotal(15000, 2);

        System.out.println("Total belanja pertama: " + total1);
        System.out.println("Total belanja kedua: " + total2);
    }
}
