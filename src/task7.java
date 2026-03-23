import java.util.Scanner;

public class task7 {
    public static void reverseRead(Scanner sc, int n) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverseRead(sc, n - 1);
        System.out.print(x + " ");
    }

    public static void run(Scanner sc) {
        System.out.print("Enter count: ");
        int n = sc.nextInt();
        System.out.print("Enter numbers: ");
        reverseRead(sc, n);
        System.out.println();
    }
}