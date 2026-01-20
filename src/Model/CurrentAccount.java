package Model;

public class CurrentAccount extends Account{
    public CurrentAccount(int accNo,String name,double balance){
        super(accNo,name,balance);
    }
    @Override
    public void withdraw(double amount){
        Balance -=amount;
        System.out.println("withdraw Successfully (Current).");
    }
}
