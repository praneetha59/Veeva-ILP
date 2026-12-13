package streams;

import java.util.Arrays;
import java.util.List;

public class operationsDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10,20,30,4,5);
        nums.stream().sorted().forEach(System.out::println);
        //sorted(Comparator.reverseOrder()).forEach(System.out::println)
        //sorted(Comparator.comparingInt(n->n.length()))
        //sorted.Compartor.reverseOrder()).limit(3)
        //.distinct -> removes duplicates

        /*
        nums.stream().limit(3).forEach();
        nums.stream().skip(3).forEach();
         */
    }
}
