package builder;

public class TestCarBuilder {
    public static void main(String[] args) {
        Car car=new Car.Builder()
                .carId("101")
                .color("Red")
                .make("Abarth")
                .model("Super 140")
                .build();
        System.out.println(car);
    }
}
