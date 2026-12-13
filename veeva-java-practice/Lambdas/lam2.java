package Lambdas;

import java.util.function.Predicate;

//A Predicate accepts one argument, checks a condition and returns either true or false.
public class lam2 {
    public static void main(String[] args) {
        Predicate<Integer> p = n -> n%2==0;
        //Predicate<String> p=s->s.length()>5;
        System.out.println(p.test(100));
        System.out.println((p.test(11)));
    }
}
