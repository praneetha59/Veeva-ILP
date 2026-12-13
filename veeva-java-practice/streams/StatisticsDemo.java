package streams;
import java.util.*;

public class StatisticsDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10,3,47,45,55,66);
        IntSummaryStatistics stats = l.stream().mapToInt(n->n).summaryStatistics();
        System.out.println(stats.getSum());
        System.out.println(stats.getCount());
        System.out.println(stats.getMin());
        System.out.println(stats.getAverage());
        System.out.println(stats.getMax());
    }


}
