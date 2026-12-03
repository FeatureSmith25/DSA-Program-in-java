public class superKeyword{
    public static void main(String[] args) {

        engineeringStudent es1=new engineeringStudent();
        es1.name="Hardik";
        es1.age=22;
        es1.rollNo=78;
        es1.College="KIT Kanpur";

        es1.print();
    }
}
class student{
    String name;
    int age;
    int rollNo;
    void print(){
        System.out.print(name+" "+age+" "+rollNo+" ");
    }
}
class engineeringStudent extends student{
    String College;
    void print(){
        super.print();
        System.out.println(College);
    }
}