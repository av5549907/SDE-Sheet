package adapter.useradapter;

public class Adapter implements UserProvider {
    ResponseFromApi responseFromApi;

    public Adapter(ResponseFromApi responseFromApi) {
        this.responseFromApi = responseFromApi;
    }

    @Override
    public User getUser() {
        String luser=responseFromApi.getUser();
        User user=new User();
        user.setId("101");
        user.setName("Adarsh");
        return user;
    }
}
