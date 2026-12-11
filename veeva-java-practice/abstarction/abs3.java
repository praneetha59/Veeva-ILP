package abstarction;
abstract class Mobile{
    abstract void call();
    abstract void camera();
    void charge(){
        System.out.println("Mobile is charging");
    }
}
class Samsung extends Mobile{
    @Override
    public void call(){
        System.out.println("Samsung is calling");
    }
    @Override
    public void camera(){
        System.out.println("Samsung camera oepened");
    }
}
class Iphone extends Mobile{
    @Override
    public void call(){
        System.out.println("iphone is calling");
    }
    @Override
    public void camera(){
        System.out.println("iphone camera oepened");
    }
}
public class abs3 {
    public static void main(String[] args) {
        Mobile m;
        m = new Samsung();
        m.call();
        m.camera();
        m.charge();
        m = new Iphone();
        m.charge();
        m.camera();
        m.call();

    }

}
