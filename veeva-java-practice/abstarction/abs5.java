package abstarction;
interface Payment{
    void pay();
}
class UPI implements Payment{
    @Override
    public void pay(){
        System.out.println("payment using upi");
    }
}
class CreditCard implements Payment{
    @Override
    public void pay(){
        System.out.println("payment using credit card");
    }
}
public class abs5 {
    public static void main(String[] args) {
        Payment p;
        p = new UPI();
        p.pay();
        p= new CreditCard();
        p.pay();

    }
}
