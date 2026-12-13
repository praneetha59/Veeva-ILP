package streams;
import java.util.*;

public class ParallelDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,2,3,4,5,6);
        // Sequential stream
        l.stream().forEach(System.out::println);
        // Parallel stream
        l.parallelStream().forEach(System.out::println);
    }
}
/*
to maintain order in parallel
l.parallelStream()
 .forEachOrdered(System.out::println);
 */