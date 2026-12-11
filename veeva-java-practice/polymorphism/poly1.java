package polymorphism;
class cal{
    public int mul(int a, int b){
        return a*b;
    }
    public int mul(int a ,int b, int c){
        return a*b*c;
    }
    public int mul(int a,int b, int c,int d){
        return a*b*c*d;
    }
}

public class poly1 {
    public static void main(String[] args) {
        cal c = new cal();
        c.mul(2,3);
        c.mul(2,3,4);
        c.mul(2,3,4,5);

    }
}
