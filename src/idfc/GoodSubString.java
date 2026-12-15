package idfc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GoodSubString {
    public static void main(String[] args) {
        String str="11011000";
        System.out.println(maxmizeGoodString(str));

    }

    public static String maxmizeGoodString(String s){
        int n=s.length();
        List<String> goodSubstrings = new ArrayList<>();
        int start=0;
        int balance=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='1'){
                balance++;
            }else {
                balance--;
            }

            if(balance==0){
                String inner=s.substring(start+1,i);
                String optimized= maxmizeGoodString(inner);
                goodSubstrings.add("1"+optimized+"0");
                start=i+1;
            }
        }
        Collections.sort(goodSubstrings,Collections.reverseOrder());
        StringBuilder res=new StringBuilder();
        for(String str: goodSubstrings){
            res.append(str);
        }
        return res.toString();
    }
}
