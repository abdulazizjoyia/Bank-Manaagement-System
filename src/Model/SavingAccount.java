package Model;

public class SavingAccount extends Account {
    public SavingAccount(int accNo,String name,double balance){
        super(accNo,name,balance);
    }
    @Override
    public void withdraw(double amount){
        if (amount<=Balance){
            Balance -=amount;
            System.out.println("withdraw successfully(Saving).");
        }
    }

}
