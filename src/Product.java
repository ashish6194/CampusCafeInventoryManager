public class Product {
    static int totalProducts = 0;
    String name;
    double price;
    int quantity;

    // 1. No-argument constructor: sets default values
    Product() {
        name = "Unknown";
        price = 0;
        quantity = 0;
        totalProducts++;
    }

    Product(String name, double price, int quantity)  {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        Product.totalProducts ++;
    }

    // Copy constructor
    Product(Product obj) {
        this.name = obj.name;
        this.price = obj.price;
        this.quantity = obj.quantity;
        Product.totalProducts ++;
    }

    public double stockValue () {
        return this.price * this.quantity;
    }

    public void display () {
        System.out.println( this.name + " | Rs. " + this.price + " | qty " + this.quantity);
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
