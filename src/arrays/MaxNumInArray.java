package arrays;

import java.util.Scanner;

public class MaxNumInArray {


    public static void main(String[] args) {
//        int[] arr={1,2,3,4,4,90,34,67};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter your array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int minimum=arr[0];  //maximum=90
//        int n=arr.length;
        for(int i=1;i<n;i++){
            if(minimum>arr[i]){  //arr[7]=67   //i=7
                minimum=arr[i];
            }
        }

        System.out.println("minimum No in array :"+minimum);

    }
}
