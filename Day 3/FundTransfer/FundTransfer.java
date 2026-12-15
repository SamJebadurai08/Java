class FundTransfer {

    // 1. NEFT Transfer
    void transfer(long accountNo, double amount) {
        System.out.println("NEFT Transfer Successful");
        System.out.println("Account: " + accountNo);
        System.out.println("Amount: Rs." + amount);
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {
        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected: Limit is Rs.1 Lakh");
        } else {
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
        }
    }

    // 3. IMPS or NEFT Transfer
    void transfer(long accountNo, double amount, boolean is_immediate) {
        if (is_immediate) {
            double charge = 5 + (5 * 18 / 100.0);
            System.out.println("IMPS Transfer Successful");
            System.out.println("Amount: Rs." + amount);
            System.out.println("Charge: Rs." + charge);
            System.out.println("Total Deducted: Rs." + (amount + charge));
        } else {
            transfer(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobile, int amount) {
        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Amount: Rs." + amount);
    }

    public static void main(String[] args) {
        FundTransfer f = new FundTransfer();

        f.transfer(123456789L, 5000.0);
        System.out.println();

        f.transfer("user@upi", 50000.0);
        System.out.println();

        f.transfer(987654321L, 10000.0, true);
        System.out.println();

        f.transfer("9876543210", 2000);
    }
}