import java.util.Scanner;

public class Question22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        System.out.print("Enter a number (0 to stop): ");
        int number = input.nextInt();
        while (number != 0) {
            sum += number;
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextInt();
        }
        System.out.println("The sum is: " + sum);
        input.close();
    }
}
