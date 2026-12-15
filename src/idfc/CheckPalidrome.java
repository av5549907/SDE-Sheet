package idfc;

public class CheckPalidrome {
    public static void main(String[] args) {
        String s="A man, a plan, a canal: Panama";
        s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        System.out.println(s);
        System.out.println(isValid(s));

    }

    public static boolean isValid(String s){
        int l=0,r=s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return  true;
    }
}
