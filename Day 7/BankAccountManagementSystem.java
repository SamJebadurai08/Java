class BankAccount {
    int accountNumber;
    double balance;
    static double annualInterestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double rate) {
        annualInterestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * annualInterestRate / 100.0;
    }

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest at " + annualInterestRate + "%: "
                + calculateInterest(balance));
    }
}

public class BankAccountManagementSystem {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Initial interest rate:");
        a1.display();
        a2.display();

        BankAccount.setInterestRate(7.5);

        System.out.println("\nAfter revising the interest rate:");
        a1.display();
        a2.display();

        System.out.println("Interest for balance 5000: "
                + BankAccount.calculateInterest(5000));
    }
}

