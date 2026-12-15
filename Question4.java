public class Question42 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.length = 8;
        rectangle.width = 5;
        System.out.println("Length: " + rectangle.length);
        System.out.println("Width: " + rectangle.width);
        System.out.println("Area: " + rectangle.calculateArea());
    }
}

class Rectangle {
    public double length;
    public double width;

    public double calculateArea() {
        return length * width;
    }
}
