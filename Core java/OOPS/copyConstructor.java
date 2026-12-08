class Student {
    int id;
    String name;

    // Parameterized constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Copy constructor
    Student(Student other) {
        this.id = other.id;
        this.name = other.name;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        Student original = new Student(101, "Rahul");
        Student copy = new Student(original);

        System.out.println("Original object:");
        original.display();

        System.out.println("Copied object:");
        copy.display();
    }
}
