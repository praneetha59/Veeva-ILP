package polymorphism;
class Add{
    public int addi(int a,int b){
        return a+b;
    }
    public double addi(double a,double  b,double c){
        return a+b+c;
    }
    public String addi(String a, String b){
        return a+b;
    }
}
public class poly2 {
    public static void main(String[] args) {
        Add a = new Add();
        a.addi(10,20);
        a.addi(1,2,3);
        a.addi("Hello","Praneetha");
    }

}
