
class Product {

    int id;
    String name;
    double price;

    Product(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {

    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {

        super(id, name, price);

        this.warrantyMonths = warranty;
        this.brand = brand;
    }

    double finalPrice() {

        // Parent provides the original product price.
        // ElectronicProduct adds 18% GST.
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {

    int ram;
    int storage;
    int battery;

    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery,
               double discount) {

        super(id, name, price, warranty, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = discount;
    }

    double finalPrice() {

        // First calculate GST using ElectronicProduct.
        // Then subtract the smartphone exchange discount.
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {

        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

public class OnlineShoppingProductChain {

    public static void main(String[] args) {

        Smartphone s = new Smartphone(
            101, "Galaxy", 50000,
            24, "Samsung",
            8, 256, 5000,
            5000
        );

        s.display();
    }
}
