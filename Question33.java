public class Question33 {
    public static void main(String[] args) {
        int[] numbers = {45, 62, 50, 78, 33, 91, 51, 20};
        int count = 0;
        for (int number : numbers) {
            if (number > 50) {
                count++;
            }
        }
        System.out.println("Values greater than 50: " + count);
    }
}
