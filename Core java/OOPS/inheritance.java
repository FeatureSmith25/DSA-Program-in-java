public class inheritance {
    public static void main(String[] args) {
        engineeringStudent es=new engineeringStudent();
        es.markAttendance();
        es.attendLab();

        student s1=new student();
        s1.markAttendance();
        // s1.attendLab(); wrong method


        CSEEngineeringStudent cs1= new CSEEngineeringStudent();
        cs1.attendCSELab();
        cs1.markAttendance();
        cs1.attendLab();

        medicalStudent ms1=new medicalStudent();
        ms1.markAttendance();
        ms1.medicalLabAttendance();
    }   
}
class student{
    String name;
    int age;
    void markAttendance(){
        System.out.println("attendance marked");
    }
}
class engineeringStudent extends student{
    void attendLab(){
        System.out.println("Lab attended");
    }
}
/* 
Simple Inheritance

student class => engineeringStudent
*/


class CSEEngineeringStudent extends engineeringStudent{
    void attendCSELab(){
    }
}
/*
Multi level inheritancce

student->engineeringStudent->CSEengineeringStudent
*/


class medicalStudent extends student{
    void medicalLabAttendance(){
        System.out.println("Medical Lab Attendance Marked");
    }
}
/*
Hirarichal Inheritance

                  student
                 /      \
engineeringStudent      medicalStudent
*/