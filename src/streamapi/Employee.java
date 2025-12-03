package streamapi;

public class Employee {
    private int id;
    private String name;
    private int salary;
    private  String dept;

    public Employee(int id, String name, int salary, String dept) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.dept = dept;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
    public String getSalaryGroup(int age) {
        if (age >= 2000 && age <= 10000) return "2000-10000";
        else if (age >= 11000 && age <= 20000) return "11000-20000";
        else if (age >= 21000 && age <= 30000) return "21000-30000";
        else return "30000+";
    }
}
