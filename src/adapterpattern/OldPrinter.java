package adapterpattern;

public class OldPrinter implements LegacyPrinter{
    @Override
    public void printDoc() {
        System.out.println("old printer is printing...............");
    }
}
