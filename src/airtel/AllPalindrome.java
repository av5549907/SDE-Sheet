package airtel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AllPalindrome {
    public static void main(String[] args) {
        List<String> words= Arrays.asList("aba", "adarsh","wow","xyx","vijay");
        List<String> palindrome= words.stream().filter(w->w.equalsIgnoreCase(new StringBuilder(w).reverse().toString())).collect(Collectors.toList());
        System.out.println(palindrome);

        List<Employee> employees=new ArrayList<>();
        employees.add(new Employee(1,"abc","A"));
        employees.add(new Employee(2,"abc","B"));
        employees.add(new Employee(1,"abc","C"));

    }
}
