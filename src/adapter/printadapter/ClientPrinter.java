package adapter.printadapter;

public class ClientPrinter {
    Printer adapterPrinter;

    public ClientPrinter(Printer adapterPrinter) {
        this.adapterPrinter = adapterPrinter;
    }

    public  void process(){
        adapterPrinter.print();
    }
}
