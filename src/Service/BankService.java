package Service;

import Model.Account;
import java.util.ArrayList;

public class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account opened.");
    }

    private Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public void showAccount(int accNo) {
        Account acc = findAccount(accNo);

        if (acc != null) {
            System.out.println("Account No   : " + acc.getAccountNumber());
            System.out.println("Holder Name : " + acc.getHolderName());
            System.out.println("Balance     : " + acc.getBalance());
        } else {
            System.out.println(" Account not found.");
        }
    }

    public boolean accountExists(int accNo) {
        return findAccount(accNo) != null;
    }

    public void deposit(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println(" Account not found.");
        }
    }

    public void withdraw(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println(" Account not found.");
        }
    }

    public void checkBalance(int accNo) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.println("Balance: " + acc.getBalance());
        } else {
            System.out.println(" Account not found.");
        }
    }

    public void viewAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println(" No accounts found.");
            return;
        }

        System.out.println("\n===== ALL BANK ACCOUNTS =====");

        for (Account acc : accounts) {
            System.out.println("----------------------------");
            System.out.println("Account No   : " + acc.getAccountNumber());
            System.out.println("Holder Name : " + acc.getHolderName());
            System.out.println("Balance     : " + acc.getBalance());
            System.out.println("Account Type: " + acc.getClass().getSimpleName());
        }

        System.out.println("----------------------------");
    }
}
