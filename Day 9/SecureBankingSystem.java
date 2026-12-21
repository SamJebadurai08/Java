public class SecureBankingSystem {
    
}
abstract class Account {

    final int accountNumber;
    double balance;

    static final double MIN_BALANCE = 1000;

    Account(int number, double balance) {
        this.accountNumber = number;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

class SecureBankingSystemApp {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(1001, 10000);
        CurrentAccount c = new CurrentAccount(1002, 5000);

        s.deposit(2000);
        s.withdraw(3000);
        s.display();

        System.out.println();

        c.deposit(1000);
        c.withdraw(4000);
        c.display();
    }
}