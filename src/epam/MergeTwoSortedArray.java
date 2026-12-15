package epam;

public class MergeTwoSortedArray {
    public static void main(String[] args) {
        int[] a={1,2,6,9};
        int[] b={3,5,7,9};
        int m=a.length;
        int n=b.length;
        int[] c=new int[m+n];
        int l=0,r=0,k=0;
        while (l<m&&r<n){
            if(a[l]<=b[r]){
                c[k]=a[l];
                l++;
            }else{
                c[k]=b[r];
                r++;
            }
            k++;
        }

        while (l<m){
            c[k++]=a[l++];
        }
        while (r<m){
            c[k++]=b[r++];
        }
        for (int x: c){
            System.out.print(x+" ");
        }
    }
}
