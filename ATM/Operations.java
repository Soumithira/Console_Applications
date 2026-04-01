class Operations {

    public static void checkBalance(Account acc) {
        System.out.println("Current Balance: " + acc.balance);
    }

    public static void deposit(Account acc, double amount) {
        acc.balance += amount;
        System.out.println("Amount Deposited Successfully");
    }

    public static void withdraw(Account acc, double amount) {
        if (amount <= acc.balance) {
            acc.balance -= amount;
            System.out.println("Withdraw Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void changePin(Account acc, int newPin) {
        acc.pin = newPin;
        System.out.println("PIN changed successfully");
    }
}