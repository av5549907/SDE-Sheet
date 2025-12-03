package arrays;

public class ChockletDistributionProblem {

    public int minChockDiff(int[] arr,int m){
        int n=arr.length;
        int minDiff=Integer.MAX_VALUE;
        for(int i=0;i+m-1<n;i++){
            int diff=arr[i+m-1]-arr[i];
            if(diff<minDiff)
                minDiff=diff;
        }
        return  minDiff;
    }
}
