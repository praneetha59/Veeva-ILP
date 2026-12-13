package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreatingStreams {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple","Mango","Banana");
        fruits.stream().forEach(System.out::println);
    }

}
