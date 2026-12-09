public class day99soal3 {
    public static void main(String[] args) {
        int batas = 50;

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
    }
}
