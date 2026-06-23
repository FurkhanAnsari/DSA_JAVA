package LinkedList;

public class HeadConcept {
    public static  void printLinkedList(Node head){
        while(head != null){
            System.out.print(head.data);
            head= head.next;
            if(head != null){
                System.out.print("-->");
            }
        }
    }
    public static void main(String[]args){
        Node node1 = new Node("furkhan");
        Node node2 = new Node("nousheen");
        Node node3 = new Node("soha");
        Node node4 = new Node("junaid");
        Node node5 = new Node("farhan");
        node1.next =node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
////        not accesible above
        Node head = node1;
//        //to print node1
//        System.out.println(head.data);
//        // for node2
//        System.out.println(head.next.data);
//        //for node3
//        System.out.println(head.next.next.data);

        //anothe way of printing this
        Node temp = head;
//        for(int i=0;i<3;i++){
//            System.out.println(temp.data);
//            temp =temp.next;
//        }
//        as we dont know how may elements are there so we have to use while loop
            printLinkedList(temp);
//        System.out.println(temp.data);
//        temp = temp.next;
//        System.out.println(temp.data);
//        temp = temp.next;
//        System.out.println(temp.data);
//

    }
}
