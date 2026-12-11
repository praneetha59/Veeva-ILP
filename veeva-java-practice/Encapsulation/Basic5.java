package Encapsulation;
class Bankaccount{
    private String accountNo ;
    private double balance;

    Bankaccount(String accountNo, double balance){
        this.accountNo = accountNo;
        this.balance = balance;
    }
    public String getAccountNo(){
        return accountNo;

    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

}
public class Basic5 {
    public static void main(String[] args) {
        Bankaccount b = new Bankaccount("ACC101",5000.0);
        System.out.println(b.getAccountNo());
        System.out.println(b.getBalance());
        b.setBalance(8000.0);
        System.out.println(b.getBalance());

    }
}
