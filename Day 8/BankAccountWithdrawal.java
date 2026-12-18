
class BankAccount {

    protected int accountNumber;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return balance;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance");
            return balance;
        }

        balance = balance - amount;

        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0 || balance - amount < 5000) {
            System.out.println("Minimum balance of Rs.5000 required");
            return balance;
        }

        balance = balance - amount;

        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0 || balance - amount < -50000) {
            System.out.println("Overdraft limit exceeded");
            return balance;
        }

        balance = balance - amount;

        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= 0 || balance - amount < -2000) {
            System.out.println("Withdrawal limit exceeded");
            return balance;
        }

        balance = balance - amount;

        return balance;
    }
}

public class BankAccountWithdrawal {

    public static void main(String[] args) {

        BankAccount account;

        account = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " +
                           account.withdraw(5000));

        account = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " +
                           account.withdraw(30000));

        account = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: " +
                           account.withdraw(11000));
   }
}
