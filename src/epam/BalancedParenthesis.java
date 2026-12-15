package epam;

import java.util.Stack;

public class BalancedParenthesis {
    public static void main(String[] args) {
        String str="([{}])";
        if(isValid(str)){
            System.out.println("Balanced");
        }else{
            System.out.println("Not balanced");
        }

    }

    public static boolean isValid(String str){
        if(str.length()==0)
        {
            return true;
        }
        Stack<Character> st=new Stack<>();
        int n=str.length();
        for(int  i=0;i<n;i++){
            char ch=str.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            }
            if(ch==')'||ch=='}'||ch==']') {
                if (st.isEmpty()) {
                    return false;
                }
                char top = st.peek();
                if ((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' || ch == '[')) {
                    st.pop();
                }else {
                    return false;
                }
            }

        }
        return st.isEmpty();
    }
}
