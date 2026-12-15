package factory;

public class PostgresSql implements Database{
    @Override
    public void save() {
        System.out.println("Saving in PostgresSql........................");
    }
}
