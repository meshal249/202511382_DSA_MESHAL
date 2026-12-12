public class Question49 {
    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        Circle circle2 = new Circle(2.5);

        System.out.println("Circle 1 radius: " + circle1.getRadius());
        System.out.println("Circle 1 area: " + circle1.calculateArea());
        System.out.println("Circle 2 radius: " + circle2.getRadius());
        System.out.println("Circle 2 area: " + circle2.calculateArea());

        circle2.setRadius(-3);
        System.out.println("Circle 2 radius after invalid update: " + circle2.getRadius());
        circle2.setRadius(4);
        System.out.println("Circle 2 new area: " + circle2.calculateArea());
    }
}

class Circle {
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            System.out.println("Invalid radius. Radius cannot be negative.");
        } else {
            this.radius = radius;
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
