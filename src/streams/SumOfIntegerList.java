package streams;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

public class SumOfIntegerList {
    public static void main(String[] args) {
        List<Integer> list= List.of(1,2,3,4,5);
        int x=list.stream().reduce(Integer::sum).get();
        System.out.println(x);
        int y= list.stream().reduce(Integer::max).get();
        System.out.println(y);
        int z= list.stream().reduce(Integer::min).get();
        System.out.println(z);
        int res=list.stream().reduce(1,(a, b)->a*b);
        System.out.println(res);
    }
}
