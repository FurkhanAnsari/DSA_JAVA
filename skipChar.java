package Recursion.Strings;
import javax.swing.plaf.LabelUI;
import java.util.ArrayList;
import java.util.List;
public class skipChar {
    public static void main(String[] args) {
////        skip("","baccdah");
//        System.out.println(skipappnotapple("bacapplecdaapphapple"));
//        subset("" , "abc");
//        ArrayList<String>  list = subsetList("","abc");
//        System.out.println(list);
        int [] arr = {2,3,4,5,6};
        List<List<Integer>> ans = subarrays(arr);
        for(List<Integer> list : ans){
            System.out.println(list);
        }

    }
    public static List<List<Integer>> subarrays(int [] arr ){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n = outer.size();
            for(int i =0;i<n;i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }

        }
        return outer;
    }
    public static ArrayList<String> subsetList( String p , String up){
        if(up.isEmpty()){
            ArrayList<String> List = new ArrayList<>();
            List.add(p);
            return List ;
        }
        char ch = up.charAt(0);
        ArrayList<String> Left = subsetList(p+ch,up.substring(1));
        ArrayList<String> Right = subsetList(p,up.substring(1));

        Left.addAll(Right);
        return Left;
    }
    public static void subset( String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        subset(up.charAt(0)+p,up.substring(1));
        subset(p,up.substring(1));
    }
    public static void skip(String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if(ch == 'a'){
            skip(p,up.substring(1));
        }else{
           skip(p+ch,up.substring(1));
        }
    }
    public static String skipwithoutp( String up){
        String ans = "";
        if(up.isEmpty()){
            return ans;
        }

        char ch = up.charAt(0);
        if(ch == 'a'){
            return skipwithoutp(up.substring(1));
        }else{
            ans+=ch;
            return ans + skipwithoutp(up.substring(1));
        }

    }
    public static String skipapple( String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("apple")){
            return skipapple(up.substring(5));
        }else{

            return up.charAt(0) + skipapple(up.substring(1));
        }

    }
    public static String skipappnotapple( String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipappnotapple(up.substring(3));
        }else{

            return up.charAt(0) + skipappnotapple(up.substring(1));
        }

    }
}
