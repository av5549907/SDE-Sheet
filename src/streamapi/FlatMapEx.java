package streamapi;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMapEx {
    public static void main(String[] args) {
        List<List<Integer>> list= List.of(Arrays.asList(1,2,3,4,5),Arrays.asList(2,3,4,5,567),Arrays.asList(9,2,3,48,9));
        List<Integer> res=list.stream().flatMap(List::stream).collect(Collectors.toList());
        List<String> sentences = List.of(
                "Hello world",
                "Hello Deep",
                "Deep loves the world"
        );

        List<String> rt=sentences.stream().flatMap(sentence->Arrays.stream(sentence.split("\\s+")))
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(rt);

        String str="geeksforgeeks";
        String s="geeks are preparing for exam";

        System.out.println(findFirstNonRepeatingChar(str).get());
        System.out.println(findFirstRepeatingCharacter(str).get());
        Map<Character,Long> freq=str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(freq);

        String result= Arrays.stream(s.split("\\s+"))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(result);

        String rev=Arrays.stream(s.split("\\s+")).map(word->new StringBuilder(word)
                .reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(rev);

    }

    public static Optional<Character> findFirstNonRepeatingChar(String str){
        Map<Character,Long> freq=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        return str.chars()
                .mapToObj(c->(char)c)
                .filter(c->freq.get(c)==1).findFirst();
    }

    public static Optional<Character> findFirstRepeatingCharacter(String str){
        Set<Character> set=new HashSet<>();
        return str.chars().mapToObj(c->(char)c).filter(c->!set.add(c)).findFirst();
    }

}
