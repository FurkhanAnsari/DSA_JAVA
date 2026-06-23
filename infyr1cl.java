import java.util.ArrayList;

public class infyr1cl {
    public static int codedLength(String str){
        StringBuilder sb = new StringBuilder();
        char p = str.charAt(0);
        int count =1;
        for(int i=1;i<str.length();i++){
            char c = str.charAt(i);
            if(c == p){
                count++;
            }else{
                sb.append(p);
                sb.append(count);
//                sb.insert(count,p);
//                sb.
                System.out.println(sb);
                p=c;
                count =1;
            }
            if(i == str.length()-1){
                sb.append(c);
                sb.append(count);
//                sb.insert(count,c);
            }
        }
        return sb.length();
    }
    public static void main(String[] args) {
        String s ="aaabbaaa";
        ArrayList<Character> ar = new ArrayList<>();
        for(char c : s.toCharArray()){
            if(!(ar.contains(c))){
                ar.add(c);
            }
        }
        int maxlencoded = codedLength(s);
        while(!ar.isEmpty()){
            StringBuilder sbstr = new StringBuilder();
            char rem = ar.getFirst();
            for(int i =0 ;i< s.length();i++){
                char ic = s.charAt(i);
                if(ic != rem){
                    sbstr.append(ic);
                }
            }
            maxlencoded =Math.max(maxlencoded,codedLength(sbstr.toString()));
            ar.removeFirst();
        }

    }
}
