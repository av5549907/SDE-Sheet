package epam;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,6,8,9};
        int x=10;
        int l=0,r=arr.length-1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<=r;i++){
            int need=x-arr[i];
            if(map.containsKey(need)){
                map.put(need,map.get(need));
                System.out.println(i+" "+map.get(need));
            }
            map.put(arr[i],i);
        }
    }
}
