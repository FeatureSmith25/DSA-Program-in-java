public class static_keyword {
    public static void main(String[] args) {
        student s1= new student("Hardik", 22, 78);
        student s2=new student("Aditya",21, 17);

        System.out.println(s1.name+" "+s1.age+" "+s1.rollNo+" "+s1.college);
        System.out.println(s2.name+" "+s2.age+" "+s2.rollNo+" "+s2.college);
    }
}
class student{
        String name;
        int age;
        int rollNo;
        static String college;

        student(String name, int age, int rollNo){
            this.name= name;
            this.age=age;
            this.rollNo=rollNo;
        }
        static{
            college="KIT Kanpur";
        }
    }