import java.util.Scanner;

public class task8 {
    public static boolean allDigits(String s, int index) {
        if (index == s.length()) return true;
        if (!Character.isDigit(s.charAt(index))) return false;
        return allDigits(s, index + 1);
    }

    public static void run(Scanner sc) {
        System.out.print("Enter string: ");
        String s = sc.next();
        System.out.println(allDigits(s, 0) ? "Yes" : "No");
    }
}