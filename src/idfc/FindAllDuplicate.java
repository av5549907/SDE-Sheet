package idfc;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindAllDuplicate {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,2,3,4,3,5,2,7,5);
        List<Integer> res= list.stream().collect(Collectors
                .groupingBy(x->x,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x->x.getValue()>1)
                .map(x->x.getKey())
                .collect(Collectors.toList());
        System.out.println(res);

    }
}
