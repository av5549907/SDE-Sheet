package epam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagram {
    public static void main(String[] args) {
        String[] str={"eat","tea","tan","ate","nat","bat"};
        int n= str.length;
        HashMap<String, List<String>> hm=new HashMap<>();
        for (int i=0;i<n;i++){
            char[] ch=str[i].toCharArray();
            Arrays.sort(ch);
            String keys=String.valueOf(ch);
            hm.putIfAbsent(keys,new ArrayList<>());
            hm.get(keys).add(str[i]);
        }
        System.out.println(hm.values());
    }
}
