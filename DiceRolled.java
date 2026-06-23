package Recursion;

import java.util.ArrayList;

public class DiceRolled {
    public static void main(String[] args) {
//        outcomes("",4);
        System.out.println(outcomesList("",4));
    }
    static void outcomes(String p, int target){
        if(target == 0){
            System.out.println(p);
            return;
        }
        for(int i=1;i<= target;i++){
            outcomes(p+i,target-i);
        }
    }
    static ArrayList<String> outcomesList(String p, int target){
        if(target == 0){
            ArrayList<String> list  = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        for(int i=1;i<=6 && i<= target;i++){
            ans.addAll(outcomesList(p+i,target-i));
        }
        return ans;
    }
}
