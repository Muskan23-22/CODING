import java.util.Scanner;

public class BankAccount {
    private double balance = 1000;
    private boolean loggedIn = false;

    void login(String username, String password) {
        if (username.equals("admin") && password.equals("1234")) {
            loggedIn = true;
            System.out.println("Login Successful");
        } else {
            loggedIn = false;
            System.out.println("Invalid Username or Password");
        }
    }

    void deposit(double amount) {
        if (!loggedIn) {
            System.out.println("Please login first.");
            return;
        }

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void withdraw(double amount) {
        if (!loggedIn) {
            System.out.println("Please login first.");
            return;
        }

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Invalid Amount or Insufficient Balance");
        }
    }

    void checkBalance() {
        if (loggedIn) {
            System.out.println("Current Balance = " + balance);
        } else {
            System.out.println("Please login first.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        account.login(username, password);

        if (!account.loggedIn) {
            sc.close();
            return;
        }

        int choice;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
