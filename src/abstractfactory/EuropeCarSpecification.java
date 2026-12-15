package abstractfactory;

public class EuropeCarSpecification implements CarSpecification {
    @Override
    public void display() {
        System.out.println("Europe car specification : Fuel efficiency and pollution compliant");
    }
}
