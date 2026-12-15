package airtel;

import java.util.Objects;

public class Employee {
    private int empId;
    private String name;
    private String classroom;

    public Employee() {
    }

    public Employee(int empId, String name, String classroom) {
        this.empId = empId;
        this.name = name;
        this.classroom = classroom;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", classroom='" + classroom + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(empId, employee.empId) && Objects.equals(name, employee.name) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(empId, name, classroom);
    }
}
