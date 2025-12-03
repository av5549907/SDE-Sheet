package starpattern;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        int [] arr={1, 1, 1, 2, 5, 2, 6, 1};
       // System.out.println(topKFrequent(arr,2));

    }

    public static ArrayList<Integer> topKFrequent(int[] arr, int k) {
        // Your code here
        ArrayList<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++)
            hm.put(arr[i], hm.getOrDefault(arr[i], 0) + 1);
        List<Integer> mp = hm.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(k)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new))
                .keySet().stream().toList();
        return new ArrayList<>(mp);
    }



}
