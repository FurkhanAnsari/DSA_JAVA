package LinkedList;

public class BasicImplementaion {
    public static void main (String args[]){
            Node node1 = new Node("furkhan");
            Node node2 = new Node("nousheen");
            Node node3 = new Node("soha");
        node1.next =node2;
        node2.next = node3;
        System.out.println(node2.next.data);
        System.out.println(node1.next.next.data);

    }

}
