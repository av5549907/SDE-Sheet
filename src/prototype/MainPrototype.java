package prototype;

public class MainPrototype {
    public static void main(String[] args) {
        Shape shapeProtoType=new Circle("Red");
        ShapeClient shapeClient=new ShapeClient(shapeProtoType);
        Shape redCircle=shapeClient.createShape();
        redCircle.draw();
    }
}
