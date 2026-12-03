public class super1{
    public static void main(String[] args) {
        engineeringStudent es1=new engineeringStudent("KIT Kanpur");
        es1.print();
    }
}
class student{
    String name;
    int age;
    int rollNo;
    student(){}

    student(String name, int age, int rollNo){
        this.name=name;
        this.age=age;
        this.rollNo=rollNo;
    }
    void print(){
        System.out.print(this.name+" "+this.age+" "+this.rollNo+" ");
    }
}
class engineeringStudent extends student{
    String College;
    engineeringStudent(String College){
        super("Hardik",22,78);
        this.College=College;
    }
    void print(){
        super.print();
        System.out.println(College);
    }
}