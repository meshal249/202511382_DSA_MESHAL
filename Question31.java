public class Question31 {
    public static void main(String[] args) {
        int[] numbers = {12, 7, 25, 3, 18, 40};
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("The sum of all values is: " + sum);
    }
}
