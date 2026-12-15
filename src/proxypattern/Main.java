package proxypattern;


public class Main {
    public static void main(String[] args) {
        EmployeeDaoImplProxy employeeDaoImplProxy=new EmployeeDaoImplProxy();
        employeeDaoImplProxy.add("ADMIN",new Employee("1","Adar sh"));
    }
}
