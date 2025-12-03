package sort;

public class SelectionSort {
    public static void main(String[] args) {
        ///  {1,4,2,5,7}  n element , n-1 comparisons
        int arr[]={1,4,2,5,7};
        int b[]={1,2,3,9,4,6,8};
        System.out.println("Array Before Sorting :");
        print(b);
        System.out.println();
        insSort(b);
        System.out.println("Array After Sorting :");
        print(b);
        // deep copy ,shallow copy// read- shallow copy, write -deep copy


    }

    public  static  void insSort(int[] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            int j=i-1;
            int val=arr[i];

            while(j>=0&&arr[j]>val){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=val;
        }
    }

    public static void selSort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int min=i;

            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }

            int t=arr[i];
            arr[i]=arr[min];
            arr[min]=t;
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
