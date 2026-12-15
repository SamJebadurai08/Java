
class BankAccount {

    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long accountNumber, String holderName,
                double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount b) {
        this(b.accountNumber, b.holderName, b.balance);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    SavingsAccount(long number, String name, double balance,
                   double rate, double minimum) {

        super(number, name, balance);

        interestRate = rate;
        minimumBalance = minimum;
    }

    // Copy constructor
    SavingsAccount(SavingsAccount s) {

        super(s);

        interestRate = s.interestRate;
        minimumBalance = s.minimumBalance;
    }

    void withdraw(double amount) {

        if (balance - amount >= minimumBalance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        super.display();

        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccountUpgrade {

    public static void main(String[] args) {

        SavingsAccount a1 =
            new SavingsAccount(12345, "Sam", 10000, 5, 2000);

        // Create an exact copy
        SavingsAccount a2 = new SavingsAccount(a1);

        System.out.println("Original Account:");
        a1.display();

        System.out.println("\nCopied Account:");
        a2.display();

        System.out.println("\nWithdrawal Tests:");

        a2.withdraw(3000);
        a2.withdraw(6000);

        a2.creditInterest();

        System.out.println("\nFinal Balance:");
        System.out.println(a2.balance);
    }
}
