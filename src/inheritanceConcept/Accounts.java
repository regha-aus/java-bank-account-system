package inheritanceConcept;

public class Accounts {
    String accountHolder;
    double balance;

    public Accounts(String accountHolder,double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public void display(){
        System.out.println("Name:"+accountHolder);
        System.out.println("Balance:"+balance);
    }
}
