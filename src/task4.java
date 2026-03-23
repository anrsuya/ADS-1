import java.util.Scanner;

public class task4 {
    public static long factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static void run(Scanner sc) {
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println(factorial(n));
    }
}