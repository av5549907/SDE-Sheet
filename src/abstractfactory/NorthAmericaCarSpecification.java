package abstractfactory;

public class NorthAmericaCarSpecification implements CarSpecification {
    @Override
    public void display() {
        System.out.println("North America specification : safety feature and complaint regulation");
    }
}
