package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortStream {
    public static void main(String[] args) {

        List<String> str= Arrays.asList("Adarsh","Vijay","Anil Kumar");
        List<String> rt=str.stream().sorted((x,y)->y.length()-x.length()).collect(Collectors.toList());
        System.out.println(rt);
        List<Integer> list=Arrays.asList(3,2,1,4,5,7,2,2);
        List<Integer> sr=list.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println(sr);
    }
}
