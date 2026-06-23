import java.util.ArrayList;
import java.util.Arrays;

public class interviewbot {
    public static void main(String[] args) {
        int [] A = {3,1,2,5,3};
        Arrays.sort(A);
        int sum =0;
        int l = 1;
        int repeat = 0;
        for(int nums : A){
            sum+=nums;
            if( ((nums ^ l) != 0));{
                repeat = nums;
                break;
            }
            l++;
        }
        int n = A.length;
        int sumofn = (n+1);
        sumofn = sumofn/2;
        sumofn= n * sumofn;
        int act = sum -repeat;
        int missing = sumofn-act;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(repeat);
        list.add(missing);
        System.out.println(list);
    }
}
