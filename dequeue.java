import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;
public class dequeue {
    public static class DCricketer{
        String name;
        int runs;
        String nickName;
        DCricketer(String name , int runs,String nickName){
            this.name = name;
            this.runs =runs;
            this.nickName = nickName;
        }
    }
    public static void main(String[] args) {

        String name[] = {"Vignesh", "Dinesh", "Arjun", "Pavan"};
        int runs[] = {0, 100, 45, 10};
        String nickName[] = {"Boom", "Bam", "Vim", "Vum"};
        Deque<DCricketer> dque = new LinkedList<>();
        for(int i =0 ;i< name.length;i++){
            dque.add(new DCricketer(name[i], runs[i], nickName[i]));
        }
        for(int i =0 ;i< name.length;i++) {
            DCricketer val3;
            if( i % 2 ==0){
                val3 = dque.pollFirst();
                System.out.println(val3.name+" "+val3.runs+" "+val3.nickName);
            }else {
                val3 = dque.pollLast();
                System.out.println(val3.name+" "+val3.runs+" "+val3.nickName);
            }
        }
//        dque.addLast(new DCricketer(name[1],runs[1], nickName[1]));
//        dque.addLast(new DCricketer(name[2],runs[2], nickName[2]));
//        dque.pollFirst();
//        DCricketer vals = dque.peekFirst();
//        DCricketer val2 = dque.peekLast();
//        System.out.println(vals.name+" "+vals.runs+" "+vals.nickName);
//        System.out.println(val2.name+" "+val2.runs+" "+val2.nickName);
//        System.out.println(dque.size());


    }
}