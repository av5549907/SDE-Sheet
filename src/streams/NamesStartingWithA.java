package streams;

import java.util.Arrays;
import java.util.List;

public class NamesStartingWithA {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("Adarsh","Amit","Ballu","Atma","Sallu");
        List<String> res= str.stream().filter(ch->ch.startsWith("A")).toList();
        System.out.println(res);
//        res.add("Kallu");
//        System.out.println(res);
    }
}
