package Lambdas;

import java.util.ArrayList;
import java.util.Arrays;

public class lam6 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(30,15,10,25,20));
        list.forEach(n-> System.out.println(n));
        list.removeIf(n->n%2!=0);
        System.out.println(list);
        list.sort((a,b)->a.compareTo(b));
        list.sort((a,b)->b.compareTo(a));
        System.out.println(list);
        list.replaceAll(n->n*n);
        System.out.println(list);

    }
}
