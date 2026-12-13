package streams;

import java.util.Arrays;
import java.util.List;

public class MatchDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10,20,30);
        boolean any = l.stream().anyMatch(n->n%2==0);
        System.out.println(any);
        boolean all = l.stream().allMatch(n->n%2!=0);
        System.out.println(all);
        boolean none = l.stream().noneMatch(n->n<0);
        System.out.println(none);
    }
}

