package streams;

import java.util.Arrays;
import java.util.List;

public class CountMinMax {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(10,20,30,45);
        long count = l.stream().count();
        int min = l.stream().min(Integer::compareTo).get();
        int max = l.stream().max(Integer::compareTo).get();



    }
}
