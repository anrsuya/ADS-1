import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ASSIGNMENT 1: Recursion \n");
        System.out.println("Choose task (1-10): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1  -> task1.run(sc);
            case 2  -> task2.run(sc);
            case 3  -> task3.run(sc);
            case 4  -> task4.run(sc);
            case 5  -> task5.run(sc);
            case 6  -> task6.run(sc);
            case 7  -> task7.run(sc);
            case 8  -> task8.run(sc);
            case 9  -> task9.run(sc);
            case 10 -> task10.run(sc);
            default -> System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
