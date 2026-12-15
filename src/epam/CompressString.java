package epam;

public class CompressString {
    public static void main(String[] args) {
        int[] vis=new int[26];
        String str="geeksforgeeks";
        int n=str.length();
        StringBuilder sb=new StringBuilder();
        int count=1;
        for(int i=0;i<n;i++){
            if(i+1<n&&str.charAt(i)==str.charAt(i+1)){
                count++;
            }else {
                sb.append(str.charAt(i));
                if(count>1){
                    sb.append(count);
                }
                count=1;
            }
        }
        System.out.println(sb.toString());
    }
}
