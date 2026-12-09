import java.util.Scanner;

public class day99soal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int batas = sc.nextInt();

        for (int angka = 2; angka <= batas; angka++) {
            boolean prima = true;
            for (int i = 2; i < angka; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(angka + " ");
            }
        }
        System.out.println();

        sc.close();
    }
}
