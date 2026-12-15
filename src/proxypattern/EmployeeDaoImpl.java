package proxypattern;



public class EmployeeDaoImpl implements EmployeeDao{
    @Override
    public void add(String Client, Employee employee) {
        System.out.println("added employee............");
    }
}
