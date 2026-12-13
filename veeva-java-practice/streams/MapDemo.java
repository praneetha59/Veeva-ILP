package streams;
import java.util.Arrays;
import java.util.List;

public class MapDemo {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,2,3,4);
        l.stream().map(n->n*n).forEach(System.out::println);
    }
}
