import java.util.Scanner;

public class task3 {
    public static boolean isPrime(int n, int divisor) {
        if (n < 2) return false;
        if (divisor * divisor > n) return true;
        if (n % divisor == 0) return false;
        return isPrime(n, divisor + 1);
    }

    public static void run(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.println(isPrime(n, 2) ? "Prime" : "Composite");
    }
}