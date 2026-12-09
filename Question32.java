public class Question32 {
    public static void main(String[] args) {
        int[] numbers = {14, 56, 23, 91, 8, 67};
        int largest = numbers[0];
        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }
        System.out.println("The largest value is: " + largest);
    }
}
