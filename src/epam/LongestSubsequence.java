package epam;

import java.util.HashSet;

public class LongestSubsequence {
    public static void main(String[] args) {
        int[] arr={100, 4, 200, 1, 3, 2};
        System.out.println(subSequence(arr));

    }

    public static int subSequence(int[] arr){
        HashSet<Integer> set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        int longest=0;
        for (int x:set){
            if(!set.contains(x-1)){
               int curNum=x;
               int curSeq=1;
               while (set.contains(curNum+1)){
                  curNum+=1;
                  curSeq+=1;
               }
             longest=Math.max(longest,curSeq);
            }
        }
        return longest;
    }
}
