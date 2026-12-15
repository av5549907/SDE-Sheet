package idfc;

import java.util.*;
import java.util.stream.Collectors;

public class CommonFreeTime {
    public static void main(String[] args) {
        List<List<Interval>> intervals= Arrays.asList(
                Arrays.asList(new Interval(1,2),new Interval(5,6)),Arrays.asList(
                        new Interval(1,3)
                ), Arrays.asList(new Interval(4,5))
        );
        List<Interval> res=getCommonTime(intervals);
        System.out.println(res);
    }

    public static List<Interval> getCommonTime(List<List<Interval>> intervals){
        List<Interval> res=new ArrayList<>();
        if(intervals==null||intervals.isEmpty()){
            return res;
        }
        List<Interval> allIntervals= intervals.stream().flatMap(List::stream).collect(Collectors.toList());
        if(allIntervals.size()<2){
            return res;
        }
        Collections.sort(allIntervals,Comparator.comparingInt(Interval::getStart));

        int prevEnd=allIntervals.get(0).getEnd();
        for(int i=1;i<allIntervals.size();i++){
            Interval cur=allIntervals.get(i);
           if(prevEnd <cur.getStart()){
               res.add(new Interval(prevEnd, cur.getStart()));
               prevEnd= cur.getEnd();
           }else {
               prevEnd=Math.max(prevEnd, cur.getEnd());
           }
        }
        return  res;
    }
}
