package epam;

public class MinimumNumInSortedAndRotatedArray {
    public static void main(String[] args) {
      int[] arr={4, 5, 6, 7,  1, 2};
        System.out.println(findMin(arr));
    }
    public static int findMin(int[] arr){
        int l=0,r=arr.length-1;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr[mid]>arr[r]){
                l=mid+1;
            }else {
                r=mid;
            }
        }
        return arr[l];
    }
}
