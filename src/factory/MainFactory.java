package factory;

public class MainFactory {
    public static void main(String[] args) {
        String input="mysql";
        DatabaseFactory databaseFactory=new DatabaseFactory();
        Database db=databaseFactory.getDb(input);
        db.save();
    }

}
