package polymorphism;
class Payment{
    public void Pay(){
        System.out.println("Processing Payment");
    }
}
class CreditCard extends Payment{
    public void Pay(){
        System.out.println("Payment by card");
    }
}
class UPI extends Payment{
    public void Pay(){
        System.out.println("payment using UPI");
    }
}
class Cash extends Payment{
    public void Pay(){
        System.out.println("Payment using cash");
    }
}
public class poly5 {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new Cash();
        Payment p3 = new UPI();
        p1.Pay();
        p2.Pay();
        p3.Pay();
    }
}
