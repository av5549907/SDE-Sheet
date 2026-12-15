package adapter.printadapter;

public class Main {
    public static void main(String[] args) {

        OldPrinter oldPrinter=new OldPrinter();
        AdapterPrinter adapterPrinter=new AdapterPrinter(oldPrinter);
        ClientPrinter clientPrinter=new ClientPrinter(adapterPrinter);
        clientPrinter.process();

    }
}
