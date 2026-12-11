package polymorphism;
abstract  class Bank{
    abstract void intrest();
}
class SBI extends Bank{
    @Override
    void intrest(){
        System.out.println("Intrest is 7%");
    }
}
class HDFC extends Bank{
    @Override
    void intrest() {
        System.out.println("Intrest is 8%");
    }
}
public class ploy8 {
    public static void main(String[] args) {
        Bank b;
        b = new SBI();
        b.intrest();
        b=new HDFC();
        b.intrest();
    }
}
