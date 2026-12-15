package idfc;

public class MaximumAdjacentNumber {
    public static void main(String[] args) {
        int arr[] = {15,24,34,10,12,21,45,67};
        System.out.println(maximumAdjNum(arr));
    }

    public static int maximumAdjNum(int[] arr){
        int n=arr.length;
        int min=Integer.MAX_VALUE;
        for (int i=0;i<n;i+=2){
            int temp;
            if(i+1<n){
                temp=Integer.parseInt(String.valueOf(arr[i])+arr[i+1]);
            }else {
                temp=Integer.parseInt(String.valueOf(arr[i])+arr[i]);
            }
            min=Math.min(min,temp);
        }
        return min;
    }
}
