import java.util.HashMap;
import java.util.PriorityQueue;

class freq{
    char c ;
    int n;
    freq(char c , int n){
        this.n=n;
        this.c=c;
    }
}
public class leetcode2182 {

    public static void main(String[] args) {
//        int flag = "Rahul".compareTo("Ramu");
//        System.out.println(flag);
        String s = "xyutfpopdynbadwtvmxiemmusevduloxwvpkjioizvanetecnuqbqqdtrwrkgt";
        int repeatLimit = 1;
        HashMap<Character,Integer> hm = new HashMap<>();
        for(char c : s.toCharArray()) hm.put(c,hm.getOrDefault(c,0)+1);
        PriorityQueue<freq> pq = new PriorityQueue<>((a,b)-> b.c-a.c);
        for(char c : hm.keySet()){
            pq.add(new freq(c,hm.get(c)));
        }
        StringBuilder sb = new StringBuilder();
        while(!pq.isEmpty()){
            freq temp = pq.poll();
            if(temp.n <= 0){
                continue;
            }
            if(temp.n > repeatLimit){
                sb.repeat(temp.c,repeatLimit);
                if(temp.n-repeatLimit > 0){
                    if(!pq.isEmpty()){
                        freq temp2 = pq.poll();
                        char ch = temp2.c;
                        int val = temp2.n;
                        sb.repeat(temp2.c,1);
                        pq.add(new freq(temp.c, temp.n-repeatLimit));
                        pq.add(new freq(temp2.c,(--temp2.n)));
                    }
                }

            }else{
                sb.repeat(temp.c,temp.n);
            }
        }
        System.out.println(sb.toString());
    }
}
