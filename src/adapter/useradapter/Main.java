package adapter.useradapter;

public class Main {
    public static void main(String[] args) {
        ResponseFromApi responseFromApi=new ResponseFromApi();
        Adapter adapter=new Adapter(responseFromApi);
        UserService userService=new UserService(adapter);
        userService.processUser();
    }
}
