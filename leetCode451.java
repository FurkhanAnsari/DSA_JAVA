import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class leetCode451 {
    static class CharFrequency{
        char c ;
        int n;
        CharFrequency(char c , int n){
            this.c = c;
            this.n = n;
        }
    }
    public static void main(String[] args) {
        String s = "tree";
        HashMap<Character,Integer> hm = new HashMap<>();
        PriorityQueue<CharFrequency> pq = new PriorityQueue<>((a,b) -> b.n-a.n);
        for(char c : s.toCharArray()) hm.put(c,hm.getOrDefault(c,0)+1);
        CharFrequency [] arr = new CharFrequency [hm.size()];
        int i=0;
        for(char c : hm.keySet()){
            arr[i] = new CharFrequency(c,hm.get(c));
            i++;
        }
        pq.addAll(Arrays.asList(arr));
        StringBuilder sb = new StringBuilder();
        while(!pq.isEmpty()){
            CharFrequency x = pq.poll();
            sb.repeat(x.c,x.n);
        }
        System.out.println(sb.toString());

    }
}
