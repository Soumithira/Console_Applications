class Account {
    int id;
    int pin;
    double balance;

    Account(int id, int pin, double balance) {
        this.id = id;
        this.pin = pin;
        this.balance = balance;
    }

    boolean validatePin(int inputPin) {
        return this.pin == inputPin;
    }
}