class Consumer {
    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void setPricePerUnit(double price) {
        pricePerUnit = price;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.println("Consumer number: " + consumerNumber);
        System.out.println("Units consumed: " + units);
        System.out.println("Bill amount: Rs. " + calculateBill(units));
    }
}

public class ElectricityBillingSystem {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(501, 100);
        Consumer c2 = new Consumer(502, 250);

        System.out.println("Before rate revision:");
        c1.displayBill();
        c2.displayBill();

        Consumer.setPricePerUnit(6.25);

        System.out.println("\nAfter rate revision:");
        c1.displayBill();
        c2.displayBill();

        System.out.println("Bill for 50 units: Rs. "
                + Consumer.calculateBill(50));
    }
}