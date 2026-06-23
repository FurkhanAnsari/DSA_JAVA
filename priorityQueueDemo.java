import java.util.PriorityQueue;

public class priorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(2);
        pq.add(5);
        pq.add(10);
        int []macha = {3,1,8};
        for(int i=0;i<macha.length;i++){
            int addM = macha[i];
            pq.add(addM);
            System.out.println("Macha added: "+addM);
            System.out.println("Chicha removed: "+pq.poll());
        }


    }
}
