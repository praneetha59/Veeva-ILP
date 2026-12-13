package streams;
import java.util.*;
import java.util.stream.Collectors;

public class AdvancedCollectors {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10, 20, 30, 40, 50);
        long count = l.stream().collect(Collectors.counting());
        System.out.println(count);
        int sum = l.stream().collect(Collectors.summingInt(n -> n));
        System.out.println(count);
        double avg = l.stream().collect(Collectors.averagingInt(n -> n));
        System.out.println(avg);
        int max = l.stream().collect(Collectors.maxBy(Integer::compareTo)).get();
        System.out.println(max);
        int min = l.stream().collect(Collectors.minBy(Integer::compareTo)).get();
        System.out.println(min);

    }

    }

