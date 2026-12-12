package exceptions;
class BankAccount{
    public void withdraw(double amount) throws Exception{
        double balance = 5000;
            if(amount>balance){
                throw new Exception("Insufficient balance");
            }else {
                balance = balance - amount;
                System.out.println(balance);
            }
    }
}
public class ex7 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        try{
            b.withdraw(7000);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Transaction completed");
    }
}
