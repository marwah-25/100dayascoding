public class day98soal3 {
    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int jumlah = 10;

        for (int i = 0; i < jumlah; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
