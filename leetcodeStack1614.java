import java.util.Stack;

public class leetcodeStack1614 {
    public static void main(String[] args) {
        String s = "()(())((()()))";
        Stack<Character> stk = new Stack<>();
        int maxlen = 0;
        for(char c : s.toCharArray()){
            if(c == '('){
                stk.push('(');
            }else if(c == ')'){
                stk.pop();
            }
            maxlen = Math.max(maxlen, stk.size());
        }
        System.out.println(maxlen);
    }
}
