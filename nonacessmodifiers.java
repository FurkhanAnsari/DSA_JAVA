class cs{
//    static String branchNameis;
     static int count = 0 ;
     int bount =0;
     static void fun(){
         System.out.println(1);
     }
}
class parent{
    int k=1;
    int m=1;
     static void fun(){
        System.out.println(1);
    }
}
class child extends parent{
    int k =2;
    int m=2;
    static void fun(){
        System.out.println(2);
    }
}
public class nonacessmodifiers {
    public static void main(String[] args) {
        cs a = new cs();
        cs b = new cs();
//        System.out.println(cs.branchNameis ="hello");  //using statci to call without object
        a.count++;
        cs.count++;  // its static so we dont want any object
        b.count++;
        a.bount++;
        b.bount++;
//        System.out.println(a.count);
//        System.out.println(b.count);
//        cs.fun();
//        parent pp = new parent();
//        System.out.println(pp.k);
//        System.out.println(pp.m);
//        pp.fun();
//        child cc = new child();
//        System.out.println(cc.k);
//        System.out.println(cc.m);
//        cc.fun();

        parent pc = new child();   //prints methods (should be on both sides) of child and variables(only on parent) of parent
//        System.out.println(pc.k);
//        System.out.println(pc.m);
        pc.fun();
    }
}
