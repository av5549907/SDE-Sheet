package builder.other;

public class Main {
    public static void main(String[] args) {
        Student st=new Student.Builder()
                .age(13)
                .name("adarsh")
                .city("Delhi")
                .build();
        System.out.println(st);
    }
}
