package stringmethods;

public class NewStringMethods {
    public static void main(String[] args) {
        String str="geeks";
        System.out.println(str.repeat(5));
        System.out.println(str.isBlank());
        System.out.println(str.isEmpty());
        System.out.println(str.indent(6));
        System.out.println(str.indexOf('e')+" "+str.lastIndexOf('e'));

    }
}
