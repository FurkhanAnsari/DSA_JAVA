import java.util.Stack;

public class objectsInStack {
        public static class Cricketer{
            String name;
            int runs;
            String nickName;
            Cricketer(String name , int runs,String nickName){
                this.name = name;
                this.runs =runs;
                this.nickName = nickName;
            }
        }
        public static void main(String[] args) {
            String name[] = {"Vignesh", "Dinesh", "Arjun", "Pavan"};
            int runs[] = { 0, 100, 45, 10};
            String nickName[] = {"Boom", "Bam", "Vim", "Vum"};
            Stack<Cricketer> stk = new Stack<>();
            for(int i =0; i<name.length;i++){
                Cricketer x = new Cricketer(name[i],runs[i],nickName[i]);
                stk.push(x);
            }
//            Cricketer p1 = new Cricketer("Vignesh" , 0 , "boom");
//            stk.push(p1);
//            Cricketer p2 = new Cricketer("Dinesh" , 1000 , "bam");
//            stk.push(p2);
//            Cricketer p3 = new Cricketer("Arjun" , 45 , "vim");
//            stk.push(p3);
//            Cricketer p4 = new Cricketer("Pavan" , 10 , "vum");
//            stk.push(p4);
            Cricketer vals = stk.pop();
            System.out.println(vals.name);
            System.out.println(vals.runs);
            System.out.println(vals.nickName);
        }
    }
