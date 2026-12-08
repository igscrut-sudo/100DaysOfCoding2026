import java.util.Scanner;

public class DeretFibonacciRekursif {


    static int hitungF(int n) {
        // Base Case: suku ke-1 dan ke-2 bernilai 1
        if (n == 1 || n == 2) {
            return 1;
        }

        return hitungFibonacci(n - 1) + hitungFibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret (N): ");
        int n = input.nextInt();

        System.out.print("Deret  dari 1-" + n + ": ");
        
       
        for (int i = 1; i <= n; i++) {
            System.out.print(hitungF(i) + " ");
        }

        
    }
}
