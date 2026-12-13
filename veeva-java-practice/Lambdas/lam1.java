package Lambdas;
interface caluclate{
    int add(int a , int b);
}
public class lam1 {
    public static void main(String[] args) {
        caluclate c = (a,b) ->{
            int sum = a+b;
            return sum;
        };
    }
}
