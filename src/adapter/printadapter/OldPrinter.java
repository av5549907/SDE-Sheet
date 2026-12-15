package adapter.printadapter;

public class OldPrinter implements LegacyPrinter {
    @Override
    public void printDocument() {
        System.out.println("Printing using old printer");
    }
}
