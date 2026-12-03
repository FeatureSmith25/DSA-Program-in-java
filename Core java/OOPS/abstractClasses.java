public class abstractClasses {
    public static void main(String[] args) {
        Animal a= new Dog("Bruno");
        a.makeSound();
    }
}
abstract class Animal{
    String name;
    Animal(String name){
        this.name=name;
        System.out.println("The dog name is: "+name);
    }
    abstract void makeSound();

    void sleep(){
        System.out.println("sleeping");
    }
}

class Dog extends Animal{
    Dog(String name){
        super(name);
    }
    @Override
    void makeSound(){
        System.out.println(name+" barking sound");
    }
}

// Abstract Classes
// 1. Can not be instantiated directly
// 2. Can contain abstract method (method without implementation)
// 3. Can also contain normal methods.
// 4. Is meant to extended.

// Questions 
// 1. Can abstracct classes have constructors? --> Yes
// 2. Can abstract classes be final? --> No
// 3. Can abstract class have static method? --> Yes
// 4. Can abstract classes have private methods? --> yes but non-abstract
// 5. Can abstract classes have final method? --> yes but non-abstract
// 6. Can abstract classes have no abstract method? --> Yes