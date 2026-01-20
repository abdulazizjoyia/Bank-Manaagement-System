package Main;

import Model.*;
import Service.BankService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        BankService service = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Open Account");
            System.out.println("2. Search Account");
            System.out.println("3. Check Balance");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Show All Accounts");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1: // Open Account
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    System.out.println("Choose Account Type:");
                    System.out.println("1. Saving");
                    System.out.println("2. Current");
                    int type = sc.nextInt();

                    Account account;

                    if (type == 1) {
                        account = new SavingAccount(accNo, name, balance);
                    } else {
                        account = new CurrentAccount(accNo, name, balance);
                    }

                    service.addAccount(account);
                    break;

                case 2: // Search Account
                    System.out.print("Enter Account Number: ");
                    int searchNo = sc.nextInt();
                    service.showAccount(searchNo);
                    break;

                case 3: // Check Balance
                    System.out.print("Enter Account Number: ");
                    int balNo = sc.nextInt();
                    service.checkBalance(balNo);
                    break;

                case 4: // Deposit
                    System.out.print("Enter Account Number: ");
                    int depNo = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double depAmount = sc.nextDouble();

                    service.deposit(depNo, depAmount);
                    break;

                case 5: // Withdraw
                    System.out.print("Enter Account Number: ");
                    int withNo = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double withAmount = sc.nextDouble();

                    service.withdraw(withNo, withAmount);
                    break;

                case 6: // Show All Accounts
                    service.viewAllAccounts();
                    break;

                case 7: // Exit
                    System.out.println("👋 Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
}
