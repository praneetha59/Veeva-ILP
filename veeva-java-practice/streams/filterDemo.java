package streams;

import java.util.Arrays;
import java.util.List;

public class filterDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10,20,30);
        l.stream().filter(n->n%2==0).forEach(System.out::println);
    }
}
