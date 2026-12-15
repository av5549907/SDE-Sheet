package factory;

public class DatabaseFactory {

    public Database getDb(String input){
        if("mysql".equalsIgnoreCase(input)){
            return  new MySqlDB();
        } else if ("postgresSql".equalsIgnoreCase(input)) {
            return new PostgresSql();
        }
        return null;
    }
}
