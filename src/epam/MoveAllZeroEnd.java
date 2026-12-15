package epam;

public class MoveAllZeroEnd {
    public static void main(String[] args) {
        int[] arr={1,0,3,6,0,0,8,9,0,3};
        int k=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]!=0){
                arr[k++]=arr[i];
            }
        }
        for(int i=k;i< arr.length;i++){
            arr[i]=0;
        }
        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}
