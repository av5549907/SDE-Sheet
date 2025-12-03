package sort;

public class BubbleSort {

    public static void main(String[] args) {
      ///  {1,4,2,5,7}  n element , n-1 comparisons
        int arr[]={1,4,2,5,7};
        int b[]={1,2,3,9,4,6,8};
        System.out.println("Array Before Sorting :");
        print(b);
        System.out.println();
        bubbleSort(b);
        System.out.println("Array After Sorting :");
        print(b);
        // deep copy ,shallow copy// read- shallow copy, write -deep copy


    }


    public static  void bubbleSort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]<arr[j]){
                    int t=arr[i];
                    arr[i]=arr[j];
                    arr[j]=t;
                }
            }
        }
    }

    public static void print(int[] arr){
//        int n=arr.length;

//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]+" ");
//        }

        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}
