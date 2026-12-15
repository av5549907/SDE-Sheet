package immutability;

public class Main {
    public static void main(String[] args) {
        Address address=new Address("Varanasi","UP");
        Employee e=new Employee(1,"Priya",address);
        System.out.println(e);
        address.setCity("Delhi");
        System.out.println(e);
        e.getAddress().setCity("MH");
        System.out.println(e);
        System.out.println(address);
    }
}
