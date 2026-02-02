// ...existing code...
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (non-negative integer): ");
        int n = sc.nextInt();
        sc.close();

        int result = computeFibonacci(n);
        System.out.println("Fibonacci(" + n + ") = " + result);
    }

    // Simple iterative Fibonacci (deliberate bug inside)
    public static int computeFibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;

        int a = 0;
        int b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        // Deliberate bug: returns 'a' instead of 'b' for n >= 2
        return b; // Final fix
    }
}
// ...existing code...