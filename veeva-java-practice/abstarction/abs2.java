package abstarction;
abstract class Bank{
    abstract void deposit();
    abstract void withdraw();
    abstract void checkBalance();
}
class SBI extends Bank{
    @Override
    public void deposit(){
        System.out.println("SBI deposit successful");
    }

    @Override
    public void withdraw(){
        System.out.println("SBI withdrawal successful");
    }

    @Override
    public void checkBalance(){
        System.out.println("SBI balance checked");
    }
}
class HDFC extends Bank{
    @Override
    public void deposit(){
        System.out.println("HDFC deposit successful");
    }

    @Override
    public void withdraw(){
        System.out.println("HDFC withdrawal successful");
    }

    @Override
    public void checkBalance(){
        System.out.println("HDFC  balance checked");
    }
}

public class abs2 {
    public static void main(String[] args) {
        Bank b;
        b=new SBI();
        b.deposit();
        b.withdraw();
        b.checkBalance();
        b=new HDFC();
        b.deposit();
        b.withdraw();
        b.checkBalance();

    }

}
