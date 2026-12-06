import java.util.Scanner;

public class Question24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        int original = number;
        int count = 0;
        while (number > 0) {
            number /= 10;
            count++;
        }
        System.out.println(original + " has " + count + " digits");
        input.close();
    }
}
