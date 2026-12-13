package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10,11,2,14);
        List<Integer> even = l.stream().filter(n->n%2==0).collect(Collectors.toList());
        // you can use .toList instead of .collect(Collectors.toList)
    }
}
