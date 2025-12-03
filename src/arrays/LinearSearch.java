package arrays;

public class LinearSearch {

    public static void main(String[] args) {
       int arr[]={1,2,33,7654,7};
       int k=7;
        System.out.println("Element found at index: "+search(arr,k));

        if(linearSearch(arr,k))
            System.out.println("Element found");
        else
            System.out.println("Element not found");

    }
    public static int search(int [] arr, int k){
        int ans=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                ans=i;
            }
        }
        return  ans;

    }

    public  static  boolean linearSearch(int [] a,int k){
        for(int i:a){
            if(i==k)
                return  true;
        }
        return  false;
    }
}
