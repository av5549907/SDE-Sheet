package adapter.printadapter;

public class AdapterPrinter implements Printer {
    LegacyPrinter legacyPrinter;

    public AdapterPrinter(LegacyPrinter legacyPrinter) {

        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print() {

        legacyPrinter.printDocument();
    }
}
