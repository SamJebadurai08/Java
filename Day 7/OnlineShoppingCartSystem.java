class Customer {
    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        this.cartProducts = 0;
    }

    void addProducts(int quantity) {
        if (quantity > 0) {
            cartProducts += quantity;
            totalProducts += quantity;
        }
    }

    void displayCart() {
        System.out.println(name + " has " + cartProducts + " products.");
    }

    static int getTotalProducts() {
        return totalProducts;
    }
}

public class OnlineShoppingCartSystem {
    public static void main(String[] args) {
        Customer c1 = new Customer("Anu");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Chitra");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);
        c1.addProducts(1);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        System.out.println("Total products in all carts: "
                + Customer.getTotalProducts());
    }
}