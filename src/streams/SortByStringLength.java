package streams;

import java.util.Arrays;
import java.util.List;

public class SortByStringLength {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("ab","A","abcd","xyz","uyt");
        List<String> res=str.stream().sorted((x,y)->x.length()-y.length()).toList();
        System.out.println(res);
    }
}
