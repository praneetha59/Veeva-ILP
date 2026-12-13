package streams;

import java.util.stream.Stream;

public class StreamCreation {
    public static void main(String[] args) {
        Stream.of(10,20,30).forEach(System.out::println);
        Stream.generate(()->5).limit(3).forEach(System.out::println);
        Stream.iterate(2,n->n+2).limit(10).forEach(System.out::println);
    }
}
