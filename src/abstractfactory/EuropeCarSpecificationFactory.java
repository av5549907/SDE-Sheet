package abstractfactory;

public class EuropeCarSpecificationFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new HatchBack();
    }

    @Override
    public CarSpecification createCarSpecification() {
        return new EuropeCarSpecification();
    }
}
