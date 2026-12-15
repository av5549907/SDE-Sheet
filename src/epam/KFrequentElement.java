package epam;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class KFrequentElement {
    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,3};
        int k=2;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        LinkedHashMap<Integer,Integer> mp=hm.entrySet().stream().sorted((a,b)->b.getValue()-a.getValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        LinkedHashMap::new
                ));
        System.out.println(mp);
        for(Map.Entry<Integer,Integer> map:mp.entrySet()){
                System.out.println(map.getKey());
                k--;
                if(k<=0)
                    break;
        }
    }
}
