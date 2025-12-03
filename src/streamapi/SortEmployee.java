package streamapi;

import java.util.*;
import java.util.stream.Collectors;

public class SortEmployee {
    public static void main(String[] args) {
        List<Employee> emp=new ArrayList<>();
        emp.add(new Employee(1,"Adarsh",250000,"HR"));
        emp.add(new Employee(2,"Vijay",21000,"IT"));
        emp.add(new Employee(3,"Pragya",240000,"IT"));
        emp.add(new Employee(4,"Priya",240000,"HR"));
        emp.add(new Employee(5,"Sravani",2400,"HR"));


        List<Employee> emps=emp.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Employee::getName))
                .collect(Collectors.toList());
        emps.stream().forEach(e-> System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary()));
        // converting a list to map(id, employee);
        Map<Integer,Employee> mp=emp.stream().collect(Collectors.toMap(Employee::getId,e->e));

        // converting a list to map(id, employee);

        Map<String,Integer> ty=emp.stream().collect(Collectors.toMap(e->e.getName(),e->e.getName().length()));
        System.out.println(ty);
        mp.entrySet().stream().forEach(e-> System.out.println(e.getValue().getId() +" "+e.getValue().getName()));

        List<String> list=Arrays.asList("Adarsh","Vijay","Himadri");
        // comma separated String
        String sRes=list.stream().collect(Collectors.joining(","));
        System.out.println(sRes);
        // Group Employees by Department
        Map<String,List<Employee>> group=emp.stream().collect(Collectors.groupingBy(Employee::getDept));
        // Group Element By salary range
        Map<String,List<Employee>> tr= emp.stream().collect(Collectors.groupingBy(e->e.getSalaryGroup(e.getSalary())));
        // Group Element
        emp.stream().collect(Collectors.groupingBy(e->e.getSalary(),Collectors.counting()));


    }

}
