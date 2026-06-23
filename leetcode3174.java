import java.util.Stack;

public class leetcode3174 {
    public static void main(String[] args) {
        String s = "ab2c3defg6h5655555";
        Stack<Character> stk = new Stack<>();
        for(char c : s.toCharArray()){
            if(c > 47 && c < 58){
                if(stk.peek() > 96 && stk.peek() < 123){
                    if(!stk.isEmpty()) stk.pop();
                }
            }else{
                stk.push(c);
            }
        }
        System.out.println(stk.peek());
        String ans = stk.toString();
        System.out.println(ans);
    }
}
