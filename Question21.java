import java.util.Scanner;

public class Question21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        while (number >= 0) {
            System.out.print(number + " ");
            number--;
        }
        System.out.println();
        input.close();
    }
}
