import java.util.Scanner;

public class Question28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0;
        double price;
        do {
            System.out.print("Enter an item price (-1 to stop): ");
            price = input.nextDouble();
            if (price != -1) {
                total += price;
            }
        } while (price != -1);
        System.out.println("Total price: " + total);
        input.close();
    }
}
