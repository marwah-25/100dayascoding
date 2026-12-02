import java.util.Scanner;

public class day92soal3 {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = m.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = m.nextDouble();

        System.out.print("Masukkan angka ketiga: ");
        double angka3 = m.nextDouble();

        System.out.println("Angka " + angka1);
        System.out.println("Ceil: " + Math.ceil(angka1));
        System.out.println("Floor : " + Math.floor(angka1));
        System.out.println("Round: " + Math.round(angka1));

        System.out.println("Angka " + angka2);
        System.out.println("Ceil: " + Math.ceil(angka2));
        System.out.println("Floor : " + Math.floor(angka2));
        System.out.println("Round: " + Math.round(angka2));

        System.out.println("Angka " + angka3);
        System.out.println("Ceil: " + Math.ceil(angka3));
        System.out.println("Floor: " + Math.floor(angka3));
        System.out.println("Round: " + Math.round(angka3));

        m.close();
    }
    
}
