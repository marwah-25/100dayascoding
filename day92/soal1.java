import java.util.Scanner;

public class day92soal1 {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        double angka = m.nextDouble();

        System.out.println("Ceil : " + Math.ceil(angka));
        System.out.println("Floor : " + Math.floor(angka));
        System.out.println("Round: " + Math.round(angka));

    }
    
}
