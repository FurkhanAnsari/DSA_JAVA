package LinkedList;
public class lengthLinkedList {
    public static int linkedListLength(Node head){
        int count =0;
        while(head != null){
            count++;
            head = head.next;
        }
        return count;
    }
    public static int searchKey(String key , Node head){
        int index =0;
        Node temp = head;
        while(temp != null){
            if(temp.data.equals(key)){
                return index;
            }
            index++;
            temp = temp.next;
        }
        return -1;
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
    public static Node addLinkedList(int index, Node head,String data){
        Node temp = head;
        int count =0;
        if(index == 0){
            Node node6 = new Node(data);
            node6.next = head;
            head = node6;

        }
        while(count <= index) {
            if(temp == null){
                System.out.println("target index  is greater than link list");
                return head;
            }
            if (count == index-1) {
                if(temp.next == null){
                    Node node6 = new Node(data);
                    temp.next=node6;
                }else{

//              creading new node and connecting them and removing the index node by replacing it
                    Node node6 = new Node(data);
                    node6.next = temp.next;
                    temp.next = node6;
                }
            }
            temp = temp.next;
            count++;
        }
        return head;
    }
    public static boolean updateLinkedList(String key , int index , Node head){
        Node temp = head;
//        int count =0;
//        while(count <= index){
//            if(count == index){
//                   //updating the data part without creating new node
//                    temp.data=key;
//                    //creading new node and connecting them and removing the index node by replacing it.
////                Node node6 = new Node(key);
////                node6.next =temp.next.next;
////                temp.next=node6;
//            }
//            temp  = temp.next;
//            count++;
        //with for loop
        for(int i=0;i<index ;i++){
            temp = temp.next;
        }
        temp.data = key;
        return false;
    }
    public static void main(String []args){
        Node node1 = new Node("furkhan");
        Node node2 = new Node("nousheen");
        Node node3 = new Node("soha");
        Node node4 = new Node("junaid");
        Node node5 = new Node("farhan");
        node1.next =node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        Node head = node1;
        int lengthOfLinkedList = linkedListLength(head);
        System.out.println(lengthOfLinkedList);
        int searchIndex = searchKey("farhan",head);
        System.out.println(searchIndex);
        printLinkedList(head);
        updateLinkedList("bushara",2,head);
        System.out.println("After updating :");
        System.out.println();
        printLinkedList(head);
        Node nhead = addLinkedList(10,head,"hello");
        printLinkedList(nhead);

    }
}
