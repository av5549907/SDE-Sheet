package objects;

public class Employee {
    int employeeID;
    String name;
    double salary;

    public Employee(int employeeID, String name, double salary) {
        this.employeeID = employeeID;
        this.name = name;
        this.salary = salary;
    }

    public double compareTo(Employee employee){
        return this.salary-employee.salary;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public int hashCode() {
        return employeeID;
    }

    @Override
    public boolean equals(Object obj) {
        return (this.employeeID==obj.hashCode());
    }
}
