package arrays;

import java.util.HashMap;

public class PairSumDivisibleByK {

    public static  boolean pairSumDivisibleByK(int arr[],int k){
        HashMap<Integer,Integer> hm=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            int rem=((n%k)+k)%k;
            hm.put(rem,hm.getOrDefault(rem,0)+1);
        }
        for(int i=0;i<n;i++){
            int rem=((n%k)+k)%k;
            if(2*rem==k){
                if(hm.get(rem)%2==1)
                    return  false;
            } else if (rem==0){
                {
                    if(hm.get(rem)%2==1)
                        return  false;
                }
            }else{
                if(hm.get(k-rem)!=hm.get(rem)){
                    return false;
                }
            }
        }
        return  true;

    }

}
