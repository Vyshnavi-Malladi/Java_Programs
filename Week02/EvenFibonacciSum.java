import java.util.Scanner;

public class EvenFibonacciSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N (upper limit): ");
        long N = sc.nextLong();
        long sum = 0;
        long a = 1, b = 2; // Fibonacci starting with 1,2 (even terms follow pattern)
        while (a <= N) {
            if (a % 2 == 0) sum += a;
            long c = a + b;
            a = b;
            b = c;
        }
        System.out.println("Sum of even Fibonacci terms up to " + N + " is " + sum);
        sc.close();
    }
}
