public class day91soal1 {
    public static int hitungLuas(int sisi) {
        int luas = sisi * sisi;
        return luas;
    }

    public static void main(String[] args) {
        int hasil1 = hitungLuas(5);
        int hasil2 = hitungLuas(8);

        System.out.println("Luas pertama: " + hasil1);
        System.out.println("Luas kedua: " + hasil2);
    }
    
}
