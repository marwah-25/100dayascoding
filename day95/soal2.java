import java.util.Scanner;

public class day95soal2 {
    public static int hitungTotal(int hargaSatuan, int jumlahBarang) {
        return hargaSatuan * jumlahBarang;
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String namaBarang = m.nextLine();

        System.out.print("Masukkan harga satuan: ");
        int hargaSatuan = m.nextInt();

        System.out.print("Masukkan jumlah barang: ");
        int jumlahBarang = m.nextInt();

        int totalBelanja = hitungTotal(hargaSatuan, jumlahBarang);

        System.out.println("\n===== TOTAL BELANJA =====");
        System.out.println("Nama Barang  : " + namaBarang);
        System.out.println("Harga Satuan : Rp" + hargaSatuan);
        System.out.println("Jumlah       : " + jumlahBarang);
        System.out.println("Total Belanja: Rp" + totalBelanja);

        m.close();
    }
}
