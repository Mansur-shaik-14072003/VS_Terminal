package OOPS;
import java.lang.*;

class Sinfo{
    String name;
    String student_id;
    int age;
    String section;
    int year;
    String college = "aditya_university";

    void display(){
        System.out.println(name);
        System.out.println(student_id);
        System.out.println(age);
        System.out.println(section);
        System.out.println(year);
        System.out.println(college);
    }


}

public class Dataforstudent {
    public static void main(String[] args) {
        Sinfo  r = new Sinfo();
        r.name ="shaik-mansur";
        r.student_id = "25m11mc088";
        r.age = 21;
        r.display();
        
    }
    
}
