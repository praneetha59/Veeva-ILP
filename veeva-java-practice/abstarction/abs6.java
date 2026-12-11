package abstarction;
interface  Printer{
    void print();
}
interface Scanner{
    void scan();
}
interface Copier{
    void copy();
}
class SmartPrinter implements  Printer,Scanner,Copier{
    @Override
    public void scan(){
        System.out.println("sacnn");
    }
    @Override
    public void copy() {
        System.out.println("copy");
    }
    @Override
    public void print(){
        System.out.println("print");
    }
}
public class abs6 {
    public static void main(String[] args) {
        SmartPrinter sp = new SmartPrinter();
        sp.scan();
        sp.print();
        sp.copy();

    }

}