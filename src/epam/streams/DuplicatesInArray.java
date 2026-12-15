package epam.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicatesInArray {
    public static void main(String[] args) {
        int[] arr={1,1,5,6,7,7,5};
       List<Integer> res= Arrays.stream(arr).mapToObj(x->x)
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .entrySet()
                .stream().filter(x->x.getValue()!=1).map(x->x.getKey()).collect(Collectors.toList());
        System.out.println(res);
    }
}
