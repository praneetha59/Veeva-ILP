package streams;

import java.util.Arrays;
import java.util.List;

public class ReduceDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,2,3,4,5);
        int sum = l.stream().reduce(0,(a,b)->a+b);
        System.out.println(sum);
        int pro = l.stream().reduce(1,(a,b)->a*b);
        System.out.println(pro);
    }
}
