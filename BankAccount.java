import java.util.Scanner;

class BankAccount {

    double balance = 2000;

    void login() {
        System.out.println("Login Successful!");
    }

    void deposit(double a) {
        if (a > 0) {
            balance += a;
            System.out.println("Deposit Successful!");
        } else System.out.println("Invalid Amount!");
    }

    void withdraw(double a) {
        if (a > 0 && a <= balance) {
            balance -= a;
            System.out.println("Withdraw Successful!");
        } else System.out.println("Low Balance!");
    }

    void checkBalance() {
        System.out.println("Balance: Rs. " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount b = new BankAccount();
        int choice;

        do {
            System.out.println("\n--- BANKING SYSTEM ---");
            System.out.println("1. Login");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: b.login(); break;
                case 2:
                    System.out.print("Enter Amount: ");
                    b.deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter Amount: ");
                    b.withdraw(sc.nextDouble());
                    break;
                case 4: b.checkBalance(); break;
                case 5: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}