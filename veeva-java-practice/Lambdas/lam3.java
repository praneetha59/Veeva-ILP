package Lambdas;

import java.util.function.Consumer;

public class lam3 {
    public static void main(String[] args) {
        Consumer<Integer> c = n-> System.out.println(n*n);
        Consumer<Integer> c1 = n-> System.out.println(n*n*n);
        c.andThen(c1).accept(5);
    }
}
