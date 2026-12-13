package streams;

import java.util.Arrays;
import java.util.List;

public class peekDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,2,3,4,5);
        l.stream().filter(n->n%2==0).
                peek(n-> System.out.println("Filtered:"+n)).
                map(n->n*n).
                forEach(System.out::println);
    }

}
