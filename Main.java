import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {
            System.out.println("\n---- BANKING MANAGEMENT SYSTEM ----");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. View All Accounts");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Set 4-digit PIN: ");
                    int pin = sc.nextInt();

                    System.out.print("Enter Initial Balance (>=1000): ");
                    double bal = sc.nextDouble();

                    if (bal < 1000) {
                        System.out.println("Minimum balance should be 1000");
                        break;
                    }

                    Account acc = bank.createAccount(name, pin, bal);
                    System.out.println("Account Created Successfully!");
                    System.out.println("Your Account Number: " + acc.getAccountNumber());
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    pin = sc.nextInt();

                    Account user = bank.login(accNo, pin);

                    if (user == null) {
                        System.out.println("Invalid credentials or account blocked!");
                        break;
                    }

                    boolean loggedIn = true;
                    while (loggedIn) {
                        System.out.println("\n1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Transaction History");
                        System.out.println("5. Logout");

                        System.out.print("Choose: ");
                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1:
                                System.out.print("Amount: ");
                                double amt = sc.nextDouble();
                                user.deposit(amt);
                                System.out.println("Deposit successful");
                                break;

                            case 2:
                                System.out.print("Amount: ");
                                amt = sc.nextDouble();
                                if (user.withdraw(amt)) {
                                    System.out.println("Withdrawal successful");
                                } else {
                                    System.out.println("Insufficient balance / Min balance rule violated");
                                }
                                break;

                            case 3:
                                System.out.println("Balance: " + user.getBalance());
                                break;

                            case 4:
                                user.showTransactions();
                                break;

                            case 5:
                                loggedIn = false;
                                System.out.println("Logged out successfully");
                                break;
                        }
                    }
                    break;

                case 3:
                    bank.showAllAccounts();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
