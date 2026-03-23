import java.util.Scanner;

public class task1 {
    public static void printdigits(int n) {
        if (n < 0) {
            printdigits(-n);
            return;
        }
        if (n / 10 != 0) {
            printdigits(n / 10);
        }
        System.out.println(n % 10);
    }
    public static void run(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        printdigits(n);
    }
}