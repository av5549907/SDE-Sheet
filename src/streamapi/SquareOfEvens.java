package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareOfEvens {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,8);
        List<Integer> sqr=list.stream().filter(x->x%2==0).map(x->x*x).collect(Collectors.toList());
        sqr.stream().forEach(System.out::println);
        List<String> str=Arrays.asList("Adarsh","Vijay","Anil");
        List<String> names=str.stream().filter(s->s.startsWith("A")==true).collect(Collectors.toList());
        System.out.println(names);
        List<String> nmUp=str.stream().map(x->x.toUpperCase()).collect(Collectors.toList());
        System.out.println(nmUp);
        List<String> email=Arrays.asList("adarsh@gmail.com","av@reddiff.com","ty@yahho.com");
        List<String> em=email.stream().map(e->e.substring(e.indexOf('@')+1)).collect(Collectors.toList());
        System.out.println(em);
        int sum=list.stream().reduce(0,(a,b)->a+b);
        System.out.println("Sum : "+sum);
        int max=list.stream().reduce(0,(a,b)->a>b? a :b);
        System.out.println("Max : "+max);
        int min=list.stream().reduce(1,(a,b)->a<b? a :b);
        System.out.println("Min : "+min);
        int counts=str.stream().mapToInt(String::length).sum();
        System.out.println(counts);
    }
}
