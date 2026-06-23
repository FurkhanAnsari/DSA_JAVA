import java.util.Arrays;
import java.util.Stack;

public class stackleetcode682 {
    public static void main(String[] args) {
        String []ops = {"36","28","70","65","C","+","33","-46","84","C"};
        Stack<Integer> stk = new Stack<>();
        int prev = Integer.MAX_VALUE;
        for(int i =0 ;i<ops.length ;i++){
            String x = ops[i];
            if(x.equals("C")){
                stk.pop();
            } else if(x.equals("D")){
                int m = stk.peek() * 2;
                stk.push(m);
            } else if(x.equals("+")){
                int f = stk.pop();
                int s =stk.peek();
                int sum= f+s;
                stk.push(f);
                stk.push(sum);
            }else{
                int val = Integer.parseInt(ops[i]);
                if(!stk.isEmpty()) prev = stk.peek();
                stk.push(val);
            }

        }
        System.out.println(stk);
        int sum =0;
        while(!stk.isEmpty()){
            sum=sum + stk.pop();
        }
        System.out.println(sum);
    }
}
