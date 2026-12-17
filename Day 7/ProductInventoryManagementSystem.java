class Product {
    int productId;
    String name;
    double price;

    static double taxPercentage = 18.0;

    static {
        System.out.println("Inventory system loaded. Initial tax: 18%");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void setTaxPercentage(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100.0);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final price: " + calculateFinalPrice(price));
    }
}

public class ProductInventoryManagementSystem {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Keyboard", 1000);
        Product p2 = new Product(2, "Mouse", 500);

        System.out.println("\nBefore tax revision:");
        p1.display();
        p2.display();

        Product.setTaxPercentage(12.0);

        System.out.println("\nAfter tax revision:");
        p1.display();
        p2.display();

        System.out.println("Final price for Rs. 2000: "
                + Product.calculateFinalPrice(2000));
    }
}