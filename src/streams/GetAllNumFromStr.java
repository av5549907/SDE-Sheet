package streams;



import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class GetAllNumFromStr {
    public static void main(String[] args) {
        String str="21st3@4$hj";
//        List<Integer> num= Pattern.compile("\\d+").matcher(str).results().map(x->Integer.parseInt(x.group())).filter(x->x%2==0).collect(Collectors.toList());
//        System.out.println(num);

        Pattern pattern=Pattern.compile("\\d+");
        Matcher matcher=pattern.matcher(str);
        List<String> list=new ArrayList<>();
        while(matcher.find()){
            list.add(matcher.group());
        }
        System.out.println(list);

        ExecutorService executor = Executors.newFixedThreadPool(100);

        Future<String> future=executor.submit(()-> {
            return "Task is completed";
        });

    }
}
