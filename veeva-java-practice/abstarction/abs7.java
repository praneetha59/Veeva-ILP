package abstarction;
interface PaymentSystem{
    abstract void pay();
    private void welcome(){
        System.out.println("Welcome to payment system");
    }
    default void receipt(){
        welcome();
        System.out.println("Receipt generated");
    }
    static void info(){
        System.out.println("Secure payment system");
    }
}
class GooglePay implements PaymentSystem{
    @Override
    public void pay(){
        System.out.println("Payment successful through Google Pay");
    }
}
public class abs7{
    public static void main(String[] args){
        GooglePay g=new GooglePay();
        g.pay();
        g.receipt();
        PaymentSystem.info();
    }
}