package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class MaximumMeetingInOneRoom {

    public static ArrayList<Integer> maximumMeetingInOneRoom(int n,int s[],int f[]){
        ArrayList<Integer> res=new ArrayList<>();
        Meeting[] meetings=new Meeting[n];
        for(int i=0;i<n;i++){
            meetings[i]=new Meeting(s[i],f[i],i+1);
        }
        Arrays.sort(meetings,(a,b)->a.end-b.end);
        int curTime=-1;
        for(Meeting meet:meetings){
            if(meet.start>curTime){
                curTime=meet.end;
                res.add(meet.pos);
            }
        }
        res.sort(Integer::compareTo);
        return res;
    }
}
