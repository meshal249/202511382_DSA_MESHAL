import java.util.Scanner;

public class Question27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = 37;
        System.out.print("Guess the secret number: ");
        int guess = input.nextInt();
        while (guess != secret) {
            if (guess > secret) {
                System.out.println("Too high. Try again.");
            } else {
                System.out.println("Too low. Try again.");
            }
            System.out.print("Guess the secret number: ");
            guess = input.nextInt();
        }
        System.out.println("Correct! The secret number was " + secret + ".");
        input.close();
    }
}
