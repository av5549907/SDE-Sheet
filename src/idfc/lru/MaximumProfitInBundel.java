package idfc.lru;

public class MaximumProfitInBundel {
    public static void main(String[] args) {
      int[] arr={10,70,30};
        System.out.println(maxProfit(arr));
    }
    public static int maxProfit(int[] arr){
        int n=arr.length;
        int[] dp=new int[n+1];
        dp[0]=0;
        for(int i=1;i<=n;i++){ //ticket
            for(int j=1;j<=i;j++){ //bundell
                dp[i]=Math.max(dp[i],arr[j-1]+dp[i-j]);
            }
        }
        return dp[n];
    }


}
