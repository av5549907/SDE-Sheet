package adapter.useradapter;

public class UserService {
    UserProvider userProvider;

    public UserService(UserProvider userProvider) {
        this.userProvider = userProvider;
    }

    public  void processUser(){
       User user= userProvider.getUser();
        System.out.println(user);
    }
}
