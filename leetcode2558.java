import java.util.Collections;
import java.util.PriorityQueue;

public class leetcode2558 {
    public static void main(String[] args) {
        int [] gifts = {25,64,9,4,100};
        int k =4;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int x : gifts) pq.add(x);
        long giftsLeft =0;
        while(k>0){
                pq.add((int)Math.sqrt(pq.poll()));
                k--;
        }
        while(!pq.isEmpty()){
            giftsLeft+=pq.poll();
        }
        System.out.println(giftsLeft);
    }
}
