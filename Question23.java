import java.util.Scanner;

public class Question23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the password: ");
        String password = input.nextLine();
        while (!password.equals("Java123")) {
            System.out.println("Incorrect password. Try again.");
            System.out.print("Enter the password: ");
            password = input.nextLine();
        }
        System.out.println("Access granted.");
        input.close();
    }
}
