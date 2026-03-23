import java.util.Scanner;

public class task9 {
    public static int countChars(String s, int index) {
        if (index == s.length()) return 0;
        return 1 + countChars(s, index + 1);
    }

    public static void run(Scanner sc) {
        System.out.print("Enter string: ");
        String s = sc.next();
        System.out.println(countChars(s, 0));
    }
}
