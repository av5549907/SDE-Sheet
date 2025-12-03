package arrays;

import java.util.ArrayList;

public class MissingNRepeating {

    public  static ArrayList<Integer> missingNRepeating(int[] arr){
        int count=0;
        int n=arr.length;
        int repeating=-1;
        for(int i=0;i<n;i++){
            int val=Math.abs(arr[i]);
            if(arr[val-1]>0){
                arr[val-1]=-arr[val-1];
            }else{
                repeating=val;
            }
        }
        int missing=-1;
        for(int i=0;i<n;i++){
            if(arr[i]>0) {
                missing = i+1;
                break;
            }

        }
        ArrayList<Integer> res=new ArrayList<>();
        res.add(repeating);
        res.add(missing);
        return res;
    }

    public static void main(String[] args) {
        int []arr={4, 3, 6, 2, 1, 1};
        System.out.println(missingNRepeating(arr));
    }
}
