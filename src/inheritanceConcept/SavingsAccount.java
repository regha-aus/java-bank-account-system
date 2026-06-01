package inheritanceConcept;

public class SavingsAccount extends Accounts {
    double interestRate;

    public SavingsAccount(String accountHolder,double balance,double interestRate) {
        super(accountHolder, balance);
        this.interestRate=interestRate;
    }
    public void showInterest(){
        System.out.println("Interest:"+interestRate+"%");
    }
}
