import java.util.PriorityQueue;

public class preorityQueueLamdaWithclass {
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>((a,b) -> b.sname.length() -a.sname.length());
        Student student1 = new Student("furkhan",23);
        Student student2 = new Student("ansariqhadiri",23);
        pq.add(student1);
        pq.add(student2);
        Student x = pq.poll();
        System.out.println(x.sname+" "+x.age);
    }
    public static class Student{
        String sname;
        int age;
        public Student(String sname , int age){
            this.sname = sname;
            this.age = age;
        }
    }
}
