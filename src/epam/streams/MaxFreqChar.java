package epam.streams;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MaxFreqChar {
    public static void main(String[] args) {
        String str="geeksforgeeks";
       str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(x->x,Collectors.counting())).entrySet()
                .stream()
                .sorted((x,y)->y.getValue().compareTo(x.getValue())).limit(1).map(x->x.getKey()).forEach(x-> System.out.println(x));
    }
}
