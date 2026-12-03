public class copyConstructor {
    public static void main(String[] args) {
        Student original = new Student("Hardik", 22);
        Student copy = new Student(original);

        System.out.println("Original: " + original.name + ", " + original.age);
        System.out.println("Copy: " + copy.name + ", " + copy.age);
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor: creates a new Student from another Student.
    Student(Student other) {
        this.name = other.name;
        this.age = other.age;
    }
}
