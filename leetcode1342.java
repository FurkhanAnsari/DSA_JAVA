package Recursion;

public class leetcode1342 {
    static int numberOfStepsAre(int n,int count){
        if( n == 0){
            return count;
        }
        if( n%2 ==0){
            return numberOfStepsAre(n/2,count+1);
        }
        return numberOfStepsAre(n-1,count+1);
    }
    public static void main (String[]args){
        int num = 41;
        System.out.println(numberOfStepsAre(num,0));
    }
}
