class student{
    String name; // information/data/characteristics --> instance variable
    int age;
    int rollNo;
    String college;
    student(){
        System.out.println(name+" , "+age+" , "+rollNo+" , "+college);
    }
    student(String name, int age, int rollNo, String college){
        this.name=name;
        this.age=age;
        this.rollNo=rollNo;
        this.college=college;
        System.out.println(name+" , "+age+" , "+rollNo+" , "+college);
    }
}

public class constructor {
    public static void main(String[] args) {
        student s1=new student("Hardik",22, 78,"KIT");
        student s2=new student("Aditya",21, 17,"KIT");
        student s3=new student();
    }
}