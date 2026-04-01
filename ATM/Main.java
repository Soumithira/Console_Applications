import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(new Account(101, 1234, 5000));
        accounts.add(new Account(102, 5678, 10000));

        System.out.println("----- Welcome To ATM -----");

        System.out.print("Enter ID: ");
        int id = s.nextInt();

        Account currentUser = null;

        for (Account acc : accounts) {
            if (acc.id == id) {
                currentUser = acc;
                break;
            }
        }

        if (currentUser == null) {
            System.out.println("User not found");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = s.nextInt();

        if (!currentUser.validatePin(pin)) {
            System.out.println("Wrong PIN");
            return;
        }

        // Menu loop
        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int opt = s.nextInt();

            switch (opt) {
                case 1:
                    Operations.checkBalance(currentUser);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double dep = s.nextDouble();
                    Operations.deposit(currentUser, dep);
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double wit = s.nextDouble();
                    Operations.withdraw(currentUser, wit);
                    break;

                case 4:
                    System.out.print("Enter new PIN: ");
                    int newPin = s.nextInt();
                    Operations.changePin(currentUser, newPin);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}