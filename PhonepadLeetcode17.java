package Recursion;

import java.util.ArrayList;
import java.util.HashMap;

public class PhonepadLeetcode17 {
    public static void main(String[] args) {
//        System.out.println(padList("","23"));
        HashMap<Integer,String> phonepasmap = new HashMap<>();
        phonepasmap.put(2,"abc");
        phonepasmap.put(3,"def");
        phonepasmap.put(4,"ghi");
        phonepasmap.put(5,"jkl");
        phonepasmap.put(6,"mno");
        phonepasmap.put(7,"pqrs");
        phonepasmap.put(8,"tuv");
        phonepasmap.put(9,"wxyz");
//        System.out.println(phonepasmap);
//        System.out.println(padHashList("","23",phonepasmap));
        System.out.println(padListcount("","23"));

    }
    static ArrayList<String> padList(String p , String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0';
        ArrayList<String> ans = new ArrayList<>();
        for(int i = (digit-1) * 3 ; i< digit * 3; i++){
            char ch = (char) ('a' + i);
            ans.addAll(padList( p+ch ,up.substring(1)));
        }
        return ans;
    }
    static ArrayList<String> padHashList(String p , String up,HashMap<Integer,String>phonepasmap ){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0';
        String mapString = phonepasmap.get(digit);
        ArrayList<String> ans = new ArrayList<>();
        for(int i = 0 ; i< mapString.length(); i++){
            char ch = mapString.charAt(i);
            ans.addAll(padHashList( p+ch ,up.substring(1),phonepasmap));
        }
        return ans;
    }
    static int padListcount(String p , String up){
        if(up.isEmpty()){
            return 1;
        }
        int digit = up.charAt(0) - '0';
        int count = 0;
        for(int i = (digit-1) * 3 ; i< digit * 3; i++){
            char ch = (char) ('a' + i);
            count = count + (padListcount( p+ch ,up.substring(1)));
        }
        return count;
    }
}
