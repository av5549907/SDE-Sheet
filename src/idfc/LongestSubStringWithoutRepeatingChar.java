package idfc;

public class LongestSubStringWithoutRepeatingChar {
    public static void main(String[] args) {
        String str="geeksforgeeks";

        int left=0;
        int right=0;
        int n=str.length();
        boolean vis[]=new boolean[26];
        int res=0;
        while (right<n){
            while(vis[str.charAt(right) - 'a']==true){
                vis[str.charAt(left) - 'a']=false;
                left++;

            }
            vis[str.charAt(right) - 'a']=true;
            res=Math.max(res, right-left+1);
            right++;

        }
        System.out.println(res);
    }
}
