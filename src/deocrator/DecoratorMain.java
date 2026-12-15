package deocrator;

public class DecoratorMain {
    public static void main(String[] args) {
        BasePizza basePizza=new ExtraCheese(new Mashroom(new VegDelight()));
        System.out.println(basePizza.cost());
    }
}
