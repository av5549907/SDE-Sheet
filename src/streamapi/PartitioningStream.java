package streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningStream {
    public static void main(String[] args) {
        List<Employee> emp=new ArrayList<>();
        emp.add(new Employee(1,"Adarsh",250000,"HR"));
        emp.add(new Employee(2,"Vijay",21000,"IT"));
        emp.add(new Employee(3,"Pragya",240000,"IT"));
        emp.add(new Employee(4,"Priya",240000,"HR"));
        emp.add(new Employee(5,"Sravani",2400,"HR"));

        Map<Boolean,List<Employee>> partitioned=emp.stream().collect(Collectors.partitioningBy(e->e.getSalary()>=20000));
        List<Integer> ts= Arrays.asList(1,2,3,4,5,6,7,8);
        Map<Boolean,List<Integer>> evenOdd=ts.stream().collect(Collectors.partitioningBy(x->x%2==0));
        System.out.println(evenOdd);
        emp.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.groupingBy(Employee::getName)));

    }
}
