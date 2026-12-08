import java.util.Scanner;

public class day98soal2 {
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
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah deret harus lebih dari 0!");
        } else {
            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i) + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
