package arrays;

import java.util.*;

import java.util.stream.Collectors;

public class TopKFrequent {
    public static void main(String[] args) {
        int []arr={1,1,1,2,2,3};
        System.out.println(topK(arr));
    }

    public static List<Integer> topK(int[] arr){
        List<Integer> res=Arrays.stream(arr).boxed().collect(Collectors
                .groupingBy(x->x,Collectors.counting())).entrySet()
             .stream()
             .sorted(Map.Entry.<Integer,Long>comparingByValue().reversed())
             .limit(2).map(Map.Entry::getKey)
             .collect(Collectors.toList());
//     List<Integer> res=map.entrySet()
//             .stream()
//             .sorted(Map.Entry.<Integer,Long>comparingByValue().reversed())
//             .limit(5).map(Map.Entry::getKey)
//             .collect(Collectors.toList());
        System.out.println(res);
     return res;
    }
}
