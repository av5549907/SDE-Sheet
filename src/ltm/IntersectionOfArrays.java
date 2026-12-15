package ltm;

import java.util.ArrayList;
import java.util.HashSet;

public class IntersectionOfArrays {

    public static void main(String[] args) {
        int[] nums1={1,2,4,8,9,3};//list
        int[] nums2={2,4,9,18,5};
        HashSet<Integer> set=new HashSet<>();//2,
        findIntersection(set,nums1,nums2);
        System.out.println(set);

    }

    public static  void findIntersection(HashSet<Integer> res,int[] nums1,int[] nums2){
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            list.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            if(list.contains(nums2[i])){
                res.add(nums2[i]);
            }
        }
    }
}
