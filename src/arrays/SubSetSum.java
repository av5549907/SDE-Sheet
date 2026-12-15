package arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class SubSetSum {

    public static void main(String[] args) {
        int[] arr={1,3,4,7,10};
        int sum=14;
        List<List<Integer>> res=TwoSum(arr,sum);
        System.out.println(res);
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        subSetSum(arr,0,arr.length,sum,ans,new ArrayList<>());
        System.out.println(ans);

    }

    public  static void  subSetSum(int[] arr,int idx,int n,int sum,ArrayList<ArrayList<Integer>> ans,ArrayList<Integer> temp){

           if(sum==0){
               ans.add(new ArrayList<>(temp));
               return;
           }

           if(sum<0||idx>n-1)
                return;

           temp.add(arr[idx]);
           subSetSum(arr,idx+1,n,sum-arr[idx],ans,temp);
           temp.remove(temp.size()-1);
           subSetSum(arr,idx+1,n,sum,ans,temp);

    }


    public  static List<List<Integer>>  TwoSum(int [] arr,int x){
        HashSet<Integer> hs=new HashSet<>();
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            List<Integer> temp=new ArrayList<>();
            int need=x-arr[i];
            if(hs.contains(need)){
                temp.add(arr[i]);
                temp.add(need);
                res.add(temp);
            }else{
                hs.add(arr[i]);
            }
        }
      return res;
    }

}
