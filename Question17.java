import java.util.Scanner;

public class Question17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = input.next();
        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
        input.close();
    }
}
