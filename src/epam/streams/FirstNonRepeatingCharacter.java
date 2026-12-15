package epam.streams;

import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str="wwwwww";
        char res= str.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x,Collectors.counting()))
               .entrySet()
               .stream()
               .filter(x->x.getValue()==1).limit(1).map(x->x.getKey()).findFirst().orElse('$');
        System.out.println(res);
    }
}
