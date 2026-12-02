import java.util.Scanner;

public class day92soal2 {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang: ");
        double jumlahOrang = m.nextDouble();
        double kapasitasMobil = 4;
        double hasil = jumlahOrang / kapasitasMobil;

        System.out.println("Jumlah mobil yang dibutuhkan: " + Math.ceil(hasil));

    }
    
}
