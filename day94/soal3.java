import java.util.Scanner;

public class day94soal3 {
    public static void cetakPembelian(String namaBarang, int jumlahPembelian, int hargaSatuan) {
        int totalHarga = jumlahPembelian * hargaSatuan;

        System.out.println("===== INFORMASI PEMBELIAN =====");
        System.out.println("Nama Barang: " + namaBarang);
        System.out.println("Jumlah : " + jumlahPembelian);
        System.out.println("Harga Satuan : Rp" + hargaSatuan);
        System.out.println("Total Harga : Rp" + totalHarga);
    }

    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String namaBarang = m.nextLine();

        System.out.print("Masukkan jumlah pembelian: ");
        int jumlahPembelian = m.nextInt();

        System.out.print("Masukkan harga satuan: ");
        int hargaSatuan = m.nextInt();

        cetakPembelian(namaBarang, jumlahPembelian, hargaSatuan);

        m.close();
    }
    
}
