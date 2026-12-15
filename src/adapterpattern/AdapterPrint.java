package adapterpattern;

public class AdapterPrint implements Printer{
    LegacyPrinter legacyPrinter;

    public AdapterPrint(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print() {
        legacyPrinter.printDoc();
    }
}
