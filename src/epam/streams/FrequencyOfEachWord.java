package epam.streams;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfEachWord {
    public static void main(String[] args) {
        String str="Java is fun and Java is powerful";
       Arrays.stream(str.toLowerCase().split("\\s+"))
                .collect(Collectors.groupingBy(s->s,Collectors.counting())).entrySet().stream().forEach((x)-> System.out.println(x.getKey()+" "+x.getValue()));

       int[] arr={1,1,2,2,2,3,4,5,9};
        Arrays.stream(arr).mapToObj(x->x)
               .collect(Collectors.groupingBy(x->x,Collectors.counting()))
               .entrySet().stream()
               .sorted((a,b)->b.getValue().compareTo(a.getValue()))
               .limit(3)
               .mapToLong(x->x.getKey()).forEach(x-> System.out.println(x));

    }
}
