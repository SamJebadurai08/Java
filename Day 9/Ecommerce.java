public class Ecommerce {
    
}
abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    static boolean validate(double amount) {
        return amount > 0;
    }

    abstract void processPayment();

    void display() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing Credit Card Payment");
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing UPI Payment");
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment");
    }
}

class EcommerceApp {
    public static void main(String[] args) {

        Payment[] payments = {
            new CreditCard(101, 5000),
            new UPI(102, 2000),
            new NetBanking(103, 3000)
        };

        for (Payment p : payments) {

            if (Payment.validate(p.amount)) {
                p.display();
                p.processPayment();
            } else {
                System.out.println("Invalid payment");
            }

            System.out.println();
        }
    }
}