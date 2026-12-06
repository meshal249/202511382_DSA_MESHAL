import java.util.Scanner;

public class Question25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter the first number: ");
                double a = input.nextDouble();
                System.out.print("Enter the second number: ");
                double b = input.nextDouble();
                if (choice == 1) {
                    System.out.println("Result: " + (a + b));
                } else if (choice == 2) {
                    System.out.println("Result: " + (a - b));
                } else {
                    System.out.println("Result: " + (a * b));
                }
            } else if (choice != 4) {
                System.out.println("Invalid option. Please choose 1 to 4.");
            }
            System.out.println();
        } while (choice != 4);
        System.out.println("Goodbye.");
        input.close();
    }
}
