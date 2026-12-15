package epam;

public class FirstNLastOccurence {
    public static void main(String[] args) {
        int[] arr={1, 2, 4, 4, 4, 5, 6, 7};
        System.out.println(findFirst(arr,4)+" "+findLast(arr,4));

    }

    public static int findFirst(int[] arr,int x){
        int l=0,r=arr.length-1;
        int first=-1;
        while (l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==x){
                first=mid;
                r=mid-1;
            } else if (arr[mid]<x) {
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return first;
    }
    public static int findLast(int[] arr,int x){
        int l=0,r=arr.length-1;
        int last=-1;
        while (l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==x){
                last=mid;
                l=mid+1;
            } else if (arr[mid]<x) {
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return last;
    }

}
