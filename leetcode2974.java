import java.util.PriorityQueue;

public class leetcode2974 {
    public static void main(String[] args) {
        int [] nums = {5,4,2,3};
        int [] arr = new int [nums.length];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int x : nums) pq.add(x);
        for(int i=0;i<nums.length;i+=2){
            int alice = pq.poll();
            int bob = pq.poll();
            arr[i]=bob;
            arr[i+1]=alice;
        }
        for(int x : arr) System.out.println(x);
    }
}
