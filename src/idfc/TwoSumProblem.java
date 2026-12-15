package idfc;

import java.util.HashMap;
import java.util.HashSet;

public class TwoSumProblem {
    public static void main(String[] args) {
        int[]arr={1,2,4,3,8,9};
        int x=12;
        System.out.println(isPresent(arr,x));
    }

    public static boolean isPresent(int[] arr, int x){
        HashSet<Integer> map=new HashSet<>();
        for(int i: arr){
            int need=Math.abs(i-x);
            if(map.contains(need)){
                return true;
            }
            map.add(i);
        }
        return false;
    }
}
