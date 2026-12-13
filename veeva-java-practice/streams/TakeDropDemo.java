package streams;
import java.util.*;

public class TakeDropDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(2,4,6,7,8,10);
        l.stream()
                .takeWhile(n -> n % 2 == 0)
                .forEach(System.out::println);
        l.stream()
                .dropWhile(n -> n % 2 == 0)
                .forEach(System.out::println);


    }
}


/*
 A. takeWhile()
Takes elements until the condition becomes false for the first time.
B. dropWhile()
Skips elements until the condition becomes false for the first time, then keeps all remaining elements.
 */