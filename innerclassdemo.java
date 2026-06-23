class MainClass{
    String branchName = "fayazbro";
    class InnerClass{
        String son = "danish";
        class Sister{
            String sis = "bushra";
            class GrandParents{
                String gf = "khaja";
                String gm = "saheen";
            }
        }
    }
    class Vechile {
        String item = "car";

    }
}
public class innerclassdemo {
    public static void main(String[] args) {
        MainClass ob1 = new MainClass();
        System.out.println(ob1.branchName);
        MainClass.InnerClass ob2 = ob1.new InnerClass();        //creating object to innerclass
        System.out.println(ob2.son);
        MainClass.Vechile ob3 = ob1.new Vechile();
        System.out.println(ob3.item);
        MainClass.InnerClass.Sister ob4 = ob2.new Sister();     //three level inner class call.
        System.out.println(ob4.sis);
        MainClass.InnerClass.Sister.GrandParents ob5 = ob4.new GrandParents();      //four level inner class
        System.out.println(ob5.gf);
        System.out.println(ob5.gm);
    }
}
