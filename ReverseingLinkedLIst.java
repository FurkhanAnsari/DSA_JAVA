package LinkedList;
public class ReverseingLinkedLIst {
    static Node head;

    public static void reverse(){
        Node curr = head;
        Node prev = null;
        while(curr != null){
            Node nextnode = curr.next;
            curr.next=prev;
            prev=curr;
            curr=nextnode;
        }
        head = prev;
    }
    public static  void printLinkedList(Node head){
        while(head != null){
            System.out.print(head.data);
            head= head.next;
            if(head != null){
                System.out.print("-->");
            }
        }
    }
    public static void main(String[] args){
        Node node1 = new Node("furkhan");
        Node node2 = new Node("nousheen");
        Node node3 = new Node("soha");
        Node node4 = new Node("junaid");
        Node node5 = new Node("farhan");
        node1.next =node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        head = node1;
//        printLinkedList(head);
        reverse();
        printLinkedList(head);
    }
}
