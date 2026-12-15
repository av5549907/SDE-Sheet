package idfc;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str="woasp";
        Character res= str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(
                        x->x, LinkedHashMap::new,Collectors.counting()
                )).entrySet().stream().filter(x->x.getValue()==1).findFirst().map(x->x.getKey()).get();
        System.out.println(res);
    }
}
