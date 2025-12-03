package arrays;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class BaseSixtyFour {
    public static void main(String[] args) {
        String st="I am a good person";
        String str= Base64.getEncoder().encodeToString(st.getBytes());
        System.out.println(str);

        byte[] actual=Base64.getDecoder().decode(str.getBytes());
        String res=new String(actual);
        System.out.println(res);

    }
}
