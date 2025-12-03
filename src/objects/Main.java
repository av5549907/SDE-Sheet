package objects;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        HashSet<Employee> employees=new HashSet<>();
        employees.add(new Employee(101,"Pragya Sharma",12008));
        employees.add(new Employee(102,"Adarsh Sharma",20080));
        employees.add(new Employee(103,"Sanjay Sharma",12008));
        employees.add(new Employee(104,"Balu Sharma",23008));
        employees.add(new Employee(105,"Billu Sharma",20708));
        employees.add(new Employee(102,"Adarsh Sharma",20080));
//        ExecutorService executorService= Executors.newFixedThreadPool(10);
//        executorService.execute(()-> executorService.submit());
//        executorService.shutdown();

//        employees.sort(Comparator.comparingDouble(Employee::getSalary).thenComparing(Employee::getName));

        for(Employee emp:employees){
            System.out.println(emp.employeeID+"  "+emp.name+"  "+emp.salary);
        }
        List<String> names=employees.stream().map(e->e.getName()).collect(Collectors.toList());
        names.add("adarsh");
        System.out.println(names);
//        ThreadTest t1=new ThreadTest();
//        ThreadTest t2=new ThreadTest();
//        t1.start();
//        t2.start();

//        Thread t1=new Thread(()->{
//            for(int i=0;i<4;i++){
//                System.out.println(Thread.currentThread().getName()+" "+i);
//            }
//        });
//
//        Thread t2=new Thread(()->{
//            for(int i=0;i<4;i++){
//                System.out.println(Thread.currentThread().getName()+" "+i);
//            }
//        });
//
//        t1.start();
//        t2.start();
//        t1.getName();


    }

}
