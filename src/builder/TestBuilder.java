package builder;

public class TestBuilder {
    public static void main(String[] args) {
        User user=new User.Builder()
                .id("123")
                .mob("8776262789")
                .city("Delhi")
                .name("Adarsh")
                .build();
        System.out.println(user);
    }
}
