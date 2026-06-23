package LinkedList;

import java.util.HashSet;

public class cycleInLinkedList {
    static Node head;
    public static int isCycleLengthFloydsAlgo(Node head){
        Node slow = head;
        Node fast = head;
        int count = 0;
        while(slow != null && fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                count = 1;
                slow = slow.next;
                while(slow != fast){
                    slow=slow.next;
                    count++;
                }
                return count;
            }
        }
        return 0;
    }
    public static boolean isCycleFloydsAlgo(Node head){
        Node slow = head;
        Node fast = head;
        while(slow != null && fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) return true;
        }
        return false;
    }
    public static boolean isCycleHashSet(Node head){
        HashSet<Node> hs = new HashSet<>();
        Node temp = head;
        while(temp!= null){
            if(hs.contains(temp)) return true;
            hs.add(temp);
            temp = temp.next;
        }
        return false;
    }
    public static void main (String []args){
        Node node1 = new Node("furkhan");
        Node node2 = new Node("nousheen");
        Node node3 = new Node("soha");
        Node node4 = new Node("junaid");
        Node node5 = new Node("farhan");
        node1.next =node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node2;
        head = node1;
//        boolean cyclepresent = isCycleHashSet(head);
//        System.out.println(cyclepresent);
//        System.out.println(isCycleFloydsAlgo(head));
        System.out.println(isCycleLengthFloydsAlgo(head));
    }
}
