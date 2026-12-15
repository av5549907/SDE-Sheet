package ltm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LongestString {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("adarsh","alok","vedant","harshchandra","avengers");
        String res="";
        int max=0;
        for(String s:str){
            if(max<s.length()){
                max=s.length();
                res=s;
            }
        }
        System.out.println(res);
    }
}
