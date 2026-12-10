import java.util.Scanner;

public class day100soal2 {
    int hitungLuasPersegiPanjang(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        day100soal2 objek = new day100soal2();

        System.out.print("Masukkan panjang: ");
        int panjang = sc.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = sc.nextInt();

        int luas = objek.hitungLuasPersegiPanjang(panjang, lebar);
        System.out.println("Luas persegi panjang = " + luas);

        sc.close();
    }
}
