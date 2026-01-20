package Model;

public abstract class Account {
    private  int accountNumber;
    private  String holderName;
    protected  double Balance;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.Balance  = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return Balance;
    }
    public  abstract void withdraw(double amount);

    public void deposit(double amount){
        Balance += amount;
        System.out.println("Amount deposited");

    }
}
