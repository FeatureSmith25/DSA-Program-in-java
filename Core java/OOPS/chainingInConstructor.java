class student{
    String name; // information/data/characteristics --> instance variable
    int age;
    int rollNo;
    String college;
    // Chaining
    // student(){
    //     this(null, 0, 0, null);
    // }
    // student(String name){
    //     this(name, 0, 0, null);
    // }

    // student(String name, int age){
    //     this(name, age, 0, null);

    // }

    // student(String name, int age, int rollNo){
    //     this(name, age, rollNo, null);
    // }

    // student(String name, int age, int rollNo, String college){
    //     this.name=name;
    //     this.age=age;
    //     this.rollNo=rollNo;
    //     this.college=college;
    //     System.out.println(name+" , "+age+" , "+rollNo+" , "+college);
    // }

    // Other Method

    student(){
        this(null);
    }
    student(String name){
        this(name, 0);
    }

    student(String name, int age){
        this(name, age, 0);

    }

    student(String name, int age, int rollNo){
        this(name, age, rollNo, null);
    }

    student(String name, int age, int rollNo, String college){
        this.name=name;
        this.age=age;
        this.rollNo=rollNo;
        this.college=college;
        System.out.println(name+" , "+age+" , "+rollNo+" , "+college);
    }

}

public class chainingInConstructor {
    public static void main(String[] args) {
        student s1= new student();
        student s2=new student("Hardik");
        student s3=new student("Aditya", 20);
        student s4=new student("Ayush", 23,60);
        student s5=new student("abhishek", 22,9,"KIT");
    }
}