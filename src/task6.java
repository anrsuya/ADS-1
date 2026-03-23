import java.util.Scanner;

public class task6 {
    public static long power(long a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    public static void run(Scanner sc) {
        System.out.print("Enter base a: ");
        long a = sc.nextLong();
        System.out.print("Enter exponent n: ");
        int n = sc.nextInt();
        System.out.println(power(a, n));
    }
}