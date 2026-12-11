package Encapsulation;
class Bank{
    private String accountNo;
    private double balance;

    Bank(String accountNo,double balance){
        this.accountNo=accountNo;
        this.balance=balance;
    }
    public String getAccount(){
        return accountNo;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount>0){
            this.balance=this.balance+amount;
        }else{
            System.out.println("invalid");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount <= balance){
            this.balance = this.balance-amount;
        }else{
            System.out.println("Invalid credentials");
        }
    }
}
public class Basic7 {
    public static void main(String[] args) {
        Bank b = new Bank("ACC101",5000);
        System.out.println(b.getAccount());
        System.out.println(b.getBalance());
        b.withdraw(2000);
        System.out.println(b.getBalance());
        b.withdraw(10000);
        System.out.println(b.getBalance());
        b.deposit(-500);
        System.out.println(b.getBalance());
    }
}
