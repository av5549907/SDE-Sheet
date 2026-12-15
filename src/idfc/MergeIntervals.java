package idfc;

import java.util.*;
import java.util.stream.Collectors;

public class MergeIntervals {
    public static void main(String[] args) {
        List<List<Interval>> intervals= Arrays.asList(
                Arrays.asList(new Interval(1,2),new Interval(5,6)),Arrays.asList(
                        new Interval(1,3)
                ), Arrays.asList(new Interval(4,5))
        );
        List<Interval> res=merge(intervals);
        System.out.println(res);
    }

    public static List<Interval> merge(List<List<Interval>> intervals){
        List<Interval> allIntervals=intervals.stream().flatMap(List::stream).collect(Collectors.toList());
        if(allIntervals.size()<=1){
            return  allIntervals;
        }
        Collections.sort(allIntervals, Comparator.comparingInt(Interval::getStart));
        System.out.println(allIntervals);
        int  index=0;
        for(int i=1;i< allIntervals.size();i++){
            Interval cur=allIntervals.get(i);
            Interval prev=allIntervals.get(index);
            if(prev.getEnd()>= cur.getStart()){
               prev.setEnd(Math.max(cur.getEnd(), prev.getEnd()));
            }else{
                index++;
                allIntervals.set(index,cur);
            }
        }
        allIntervals.subList(index+1, allIntervals.size()).clear();
       return allIntervals;
    }
}
