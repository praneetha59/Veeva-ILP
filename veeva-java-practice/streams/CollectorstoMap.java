package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorstoMap {
    public static void main(String[] args) {
        List<String> l = Arrays.asList("Anu","panu","manu");
        Map<String,Integer> res = l.stream().collect(Collectors.toMap(n->n, n->n.length()));
        System.out.println(res);
    }
}
/*
Map<Integer,Integer> res = l.stream()
        .collect(Collectors.toMap(n -> n, n -> n*n, (a,b) -> a));

- First lambda decides the key.
- Second lambda decides the value.
- Third lambda optionally handles duplicate keys.

 */