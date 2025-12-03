package arrays;

public class MajorityElement {

    public static int majority(int[] arr){
        int count=0;
        int candidate=-1;
        for(int num:arr){
            if(count==0){
                count=1;
                candidate=num;
            } else if (num==candidate) {
                count++;
            }else {
                count--;
            }
        }
        count=0;
        for(int num:arr){
            if(num==candidate)
                count++;
        }
        if(count>arr.length/2)
            return candidate;
        return -1;
    }
}
