import java.util.Scanner;

public class day93soal2 {
    public static void cetakBarang(String namaBarang, int jumlah, int hargaSatuan) {
        System.out.println("===== DATA BARANG =====");
        System.out.println("Nama Barang: " + namaBarang);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Harga: Rp" + hargaSatuan);
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String namaBarang = m.nextLine();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = m.nextInt();

        System.out.print("Masukkan harga satuan: ");
        int hargaSatuan = m.nextInt();

        cetakBarang(namaBarang, jumlah, hargaSatuan);
    }
}
