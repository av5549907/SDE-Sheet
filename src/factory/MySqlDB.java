package factory;

public class MySqlDB implements  Database{

    @Override
    public void save() {
        System.out.println("Saving in mysql DB................");
    }
}
