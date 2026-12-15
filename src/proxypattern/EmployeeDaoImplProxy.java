package proxypattern;

import factory.Database;


public class EmployeeDaoImplProxy implements EmployeeDao{

    EmployeeDao employeeDao;
    EmployeeDaoImplProxy(){
         employeeDao=new EmployeeDaoImpl();
    }
    @Override
    public void add(String Client, Employee employee) {
        if(Client.equalsIgnoreCase("ADMIN")){
            System.out.println("data saved in DB");
            return;
        }
        System.out.println("ACCESS DENIED");

    }

}
