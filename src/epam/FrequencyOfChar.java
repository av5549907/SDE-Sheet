package epam;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfChar {
    public static void main(String[] args) {
        String str="geeksforgeeks";
        str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .entrySet().stream().forEach(x-> System.out.println(x));

    }
}
