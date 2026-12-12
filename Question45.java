public class Question45 {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.name = "Laptop";
        p1.price = 750.00;

        Product p2 = new Product();
        p2.name = "Mouse";
        p2.price = 15.50;

        Product p3 = new Product();
        p3.name = "Keyboard";
        p3.price = 30.25;

        Product[] products = {p1, p2, p3};

        for (Product product : products) {
            System.out.println("Name: " + product.name + ", Price: " + product.price);
        }
    }
}

class Product {
    public String name;
    public double price;
}
