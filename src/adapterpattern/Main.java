package adapterpattern;

import adapter.printadapter.AdapterPrinter;

public class Main {
    public static void main(String[] args) {
        OldPrinter oldPrinter=new OldPrinter();
        AdapterPrint adapterPrinter=new AdapterPrint(oldPrinter);
        adapterPrinter.print();

    }
}
