package Lambdas;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class lam5 {
    public static void main(String[] args) {
        UnaryOperator<Integer> u = n -> n*n;
        System.out.println(u.apply(5));
        BinaryOperator<Integer> b = (a,c)-> a+c;
        System.out.println(b.apply(10,20));
    }
}
