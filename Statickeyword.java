package OOPS;

class Student {
    public String studentName;  //public variable
    static String collegename = "Aditya-university"; //static variable
public void Display(){ //public method
    System.out.println("student-name: " + studentName);
}
public static void Show(){  //static method
    System.out.println("student-college: " + collegename);
}

}

public class Statickeyword {
public static void main(String[] args) {
    Student st = new Student();
    st.studentName = "shailk";
    st.Display();
    st.Show();

    Student st1 = new Student();
    st1.studentName = "mansur";
    st1.Display();
    st1.Show();


    
}
}
