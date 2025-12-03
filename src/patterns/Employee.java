package patterns;

public class Employee {
    private final String empID;
    private final String name;
    private final String city;
    private final int age;
    private final double salary;

    Employee(Builder builder){
        this.empID=builder.empID;
        this.name=builder.name;
        this.city=builder.city;
        this.age=builder.age;
        this.salary=builder.salary;
    }

    public static class  Builder{
        private final String empID;
        private final String name;
        private  String city;
        private  int age;
        private double salary;

        Builder(String empID, String name){
            this.empID = empID;
            this.name=name;
        }

       public Builder city(String city){
            this.city=city;
            return this;
        }

        public Builder age(int age){
            this.age=age;
            return  this;
        }
        public Builder salary(double salary){
            this.salary=salary;
            return  this;
        }
        public Employee build(){
            return new Employee(this);
        }

    }

    @Override
    public String toString() {
        return "Employee{" +
                "empID='" + empID + '\'' +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}
