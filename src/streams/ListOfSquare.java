package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListOfSquare {
    public static void main(String[] args) {
        List<Integer> res= Arrays.asList(1,2,3,4,5,6);
        List<Integer> square=res.stream().filter(x->x%2==0).map(x->x*x).toList();
        System.out.println(square);

    }
}
