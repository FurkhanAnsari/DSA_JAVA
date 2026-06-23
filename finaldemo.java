import org.w3c.dom.ls.LSOutput;

class A{
    final int b;
    A(){
        b =5;
    }
    final void display(){
        System.out.println("this is final");
    }
}
final class Z{
    final void display(){
        System.out.println("this is the finak method in final class");
    }
}
abstract class B{
    int d =5;

    abstract void fun();
    void bun(){
        System.out.println(5);
    }

}
class D extends B{
    void methos(){
        System.out.println("we can extend abstract classes and create objects for that classes");
    }
    void fun(){
        System.out.println("here we write the method");
    }
}
public class finaldemo {
    public static void main(String[] args) {
        A c = new A();
        System.out.println(c.b);
    }
}
