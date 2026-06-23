class Employee{
    private String  name = "ansari";
    // getter method
    String getName(){
        return name;
    }//setter method
    public void setName(String newName){
        name = newName;
    }
}
class Parent{
    Parent(int a){
        System.out.println("Parent");
    }
}
class Child extends Parent{
    Child(int c){
        super(4);
        System.out.println("chind");
    }
}
class Singleton{
    private static final Singleton instance = new Singleton();
}
public class Mainclass {
    public static void main(String[] args) {
//        Employee e = new Employee();
//        e.setName("furkhan");
//        System.out.println(e.getName());
        Child c = new Child(4);

    }
}
