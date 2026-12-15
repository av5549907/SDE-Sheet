package epam.employee;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        // IT Department
        employees.add(new Employee("Amit Sharma", "IT", 85000.00));
        employees.add(new Employee("Priya Patel", "IT", 95000.00));
        employees.add(new Employee("Rohan Das", "IT", 60000.00));

        // HR Department
        employees.add(new Employee("Sneha Reddy", "HR", 55000.00));
        employees.add(new Employee("Vikram Singh", "HR", 65000.00));

        // Finance Department
        employees.add(new Employee("Ananya Iyer", "Finance", 105000.00));
        employees.add(new Employee("Rahul Verma", "Finance", 72000.00));

        // Marketing Department
        employees.add(new Employee("Karan Malhotra", "Marketing", 50000.00));
        employees.add(new Employee("Meera Joshi", "Marketing", 78000.00));

        // Print list size to verify
        System.out.println("Total employees added: " + employees.size());
//        employees.stream().collect(Collectors.groupingBy(emp->emp.getDept()))
//                .entrySet()
//                .stream().forEach(x-> System.out.println(x));
        employees.stream().collect(Collectors.groupingBy(emp->emp.getDept()))
                .forEach((dept,emp)->
                        emp.stream().sorted(Comparator.comparingDouble(Employee::getSalary))
                                .limit(2)
                                .forEach(e-> e.setSalary(e.getSalary()*1.10)
                        ));

        Optional<Double> sal= employees.stream().map(Employee::getSalary).sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(sal);

        employees.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))))
                .forEach((dept,emp)->{
                    emp.stream().forEach(x-> System.out.println(x));
                });


    }
}
