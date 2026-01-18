import java.util.*;

public class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();
    private Random random = new Random();

    public Account createAccount(String name, int pin, double initialBalance) {
        int accNo = 100000 + random.nextInt(900000);
        Account acc = new Account(accNo, name, pin, initialBalance);
        accounts.add(acc);
        return acc;
    }

    public Account login(int accNo, int pin) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo && acc.getPin() == pin && acc.isActive()) {
                return acc;
            }
        }
        return null;
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (Account acc : accounts) {
            acc.displayAccount();
        }
    }
}
