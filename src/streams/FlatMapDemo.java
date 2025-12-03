package streams;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FlatMapDemo {
    public static void main(String[] args) {
        List<List<Integer>> list= Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(3,2,4),
                Arrays.asList(8,9,23),
                Arrays.asList(9,34,4)
        );
     List<Integer> res=list.stream().flatMap(List::stream).map(Integer::intValue).collect(Collectors.toList());
        System.out.println(res);
    }
}
