import java.util.Scanner;

public class Question26 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mark;
        do {
            System.out.print("Enter a mark between 0 and 100: ");
            mark = input.nextInt();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Try again.");
            }
        } while (mark < 0 || mark > 100);
        System.out.println("Valid mark entered: " + mark);
        input.close();
    }
}
