package prototype;

public class Circle implements Shape{
    private String color;

    public Circle(String color) {
        this.color = color;
    }

    @Override
    public Shape clone() {
        return new Circle(color);
    }

    @Override
    public void draw() {
        System.out.println("a "+color+" color circle drawn");
    }
}
