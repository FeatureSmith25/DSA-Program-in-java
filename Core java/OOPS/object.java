class Student{
    String name;      
    int age;
    int rollno;
    String college;
    
    void markAttendance(){
        System.out.println("Attendance Marked by "+ name);
    }
    void print(){
        System.out.println(name+" , "+age+" , "+rollno+" , "+college);
    }
}
public class object {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student();

        s1.name="Hardik Sachan";
        s1.age=22;
        s1.rollno=78;
        s1.college="KIT";
    
        s2.name="Aditya Sharma";
        s2.age=21;
        s2.rollno=17;
        s2.college="KIT";

        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();
    }
}