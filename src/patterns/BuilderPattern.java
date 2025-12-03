package patterns;

public class BuilderPattern {
    public static void main(String[] args) {
        Employee employee= new Employee.Builder("123","Pragya")
                .age(12)
                .city("Ghazipur")
                .salary(890000)
                .build();
        System.out.println(employee.toString());
    }
}
