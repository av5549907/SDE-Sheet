package streamapi;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InterMediateOp {
    public static void main(String[] args) {
        String st="geeksforgeeks";
        List<Character> count=st.chars().mapToObj(c->(char)c).distinct().collect(Collectors.toList());
        System.out.println(count);
        Map<Character,Long> tr= st.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(tr);
    }
}
