package string.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partitioning {
    public static void main(String[] args) {
        String s="geeksforgeeks";
//        List<Character> vw= Arrays.asList('a','e','i','o','u');
        Map<Boolean, List<Character>> res=s.toLowerCase().chars().mapToObj(c->(char)c)
                .collect(Collectors.partitioningBy(c->c=='a'||c=='e'||c=='o'||c=='i'||c=='u'));
        System.out.println("Vowel count: "+res.get(true).size());
        System.out.println("Consonent count: "+res.get(true).size());
        System.out.println("Vowel: "+res.get(true));
        System.out.println("Consonent: "+res.get(false));


//        true->['e','e']
//        false->['g','k','s',]
    }
}
