interface chaipodisupplier{
    String supplierName = "rambabu";
    int age=0;
    void display();
}
interface Owner{
    String ownerName =" rafi";
    int owenrage = 84;
    int ownerNumber = 123;
//    void boom(){
//        System.out.println("boom");

//    }
}
// extends means inheritence of data form parent class
// here owner is parent class and two shops are child classes.
class ChaiShop implements Owner,chaipodisupplier{                             //this is class

    String branchName = "boooom";
    int cupsSold;
    int pricePerCup;
//    String ownerName =" rafi";

//    int owenrage = 84;
//    int ownerNumber = 123;
    //we can aslo create function in any class
//    public void classfun( String s){
//        System.out.println("function in other class " + s);
//    }
    // creating constructor which runs ; this sould have same name as classname
//    when ever the object is created the constructor will run immediately
//    public ChaiShop(String branchName , int cupsSold,int pricePerCup ){
    ////        System.out.println("constructor here");
////        System.out.println(bn+" "+ cs+" "+ppc);
////        System.out.println(branchName);
////        System.out.println(this.branchName);
//        this.branchName=branchName;         //this keyword ascces class variables used above.
//        this.cupsSold=cupsSold;
//        this.pricePerCup=pricePerCup;
//    }
    //another method for printing the values.
    public void display(){
        System.out.println("hello");
    }
    public void revenu(){
        System.out.println("revenue: "+ (cupsSold*pricePerCup));
    }
    public void annaChaii(int n){
        cupsSold+=n;
    }
}
class XeroxShop implements Owner {
    String branchName;
    int papersSold;
    int pricePerPaper;
    //    int pricePerCup;
    //    String ownerName =" rafi";
    //    int owenrage = 84;
    public XeroxShop(String branchName, int papersSold, int pricePerPaper){
        this.branchName=branchName;
        this.papersSold=papersSold;
        this.pricePerPaper=pricePerPaper;
    }
    public void display(){
        System.out.println("Name of the branch: "+branchName);
        System.out.println("Papers sold: "+ papersSold);
        System.out.println("price per paper: "+ pricePerPaper);
        revenu();
    }
    public void revenu(){
        System.out.println("revenu of the shop : "+ (papersSold * pricePerPaper));
    }
}
class Room extends ChaiShop{
    int roomNo = 3;
    int noOfChairs = 5;
    boolean isAcRoom;
}
public class classinjava {
    public static void fun(){
        System.out.println("hello this the function in same class");
    }
    public static void main(String[] args) {
        ChaiShop branch1 = new ChaiShop();
        System.out.println(branch1.ownerName);
        System.out.println(branch1.supplierName);
        branch1.display();

//        Room r = new Room();
//        System.out.println(r.roomNo);
//        System.out.println(r.branchName);
//        System.out.println(r.owenrage);
     /*   ChaiShop branch1 = new ChaiShop();  //object of the class
        branch1.branchName="bahubali adda";
        branch1.pricePerCup=4;
        branch1.cupsSold=5;*/
//        System.out.println(branch1.branchName);
//        System.out.println(branch1.cupsSold);
      /*  ChaiShop branch2 = new ChaiShop();
        branch2.branchName="mba chai wala";*/
//        System.out.println(branch2.branchName);
       /* branch2.cupsSold=10;
        branch2.pricePerCup=3;*/
//        System.out.println(branch2.cupsSold);
        // calling methods
       /* fun();
        branch1.classfun("ansari");*/ //passing parameters in class

//        every time we have to assign keys indivdually which is time taking
//        this to solve this we use cinstructor
//        ChaiShop branch1 = new ChaiShop("Rafishop",0,7);
//        branch1.annaChaii(9);
//        branch1.display();
//        System.out.println("owner number: "+branch1.owenrage);
//        branch1.boom();
//        ChaiShop branch2 = new ChaiShop("mbachaiwala",8,3);
//        branch2.display();
//        System.out.println(branch1.cupsSold );
//        XeroxShop xbranch1 = new XeroxShop("Faizi",48, 15);
//        xbranch1.display();
//        System.out.println("owner number: "+xbranch1.owenrage);
//        xbranch1.boom();
//        Owner o1 = new Owner();   //act like normal class when objects are created
//        o1.boom();


    }
}
