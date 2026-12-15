package abstractfactory;

public class CarFactoryClientMain {
    public static void main(String[] args) {
        CarFactory factory=new NorthAmericaCarFactory();
        Car northAmericaCar=factory.createCar();
        CarSpecification specification=factory.createCarSpecification();
        northAmericaCar.assemble();
        specification.display();
    }
}
