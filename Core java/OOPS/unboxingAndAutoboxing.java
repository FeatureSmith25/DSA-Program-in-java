public class unboxingAndAutoboxing {
    public static void main(String[] args) {

        // Autoboxing
        int x=10;
        // Integer y=x; // this is modern java technique called autoboxing
        Integer y = Integer.valueOf(x); // This also can be used in modern same that above line 
        // Integer y= new Integer(x); // this was work in old java
        System.out.println(x);
        System.out.println(y);

        // Unboxing
        // Integer a=Integer.valueOf(20); //Old method
        Integer a=20; //Autoboxing
        int b=a; // unboxing

        System.out.println(a);
        System.out.println(b);
        printInteger(a);

        Integer l=10;
        Integer m=20;
        int n=l+m;
        System.out.println(n);
    }

    static void printInteger(int x){
        System.out.println(x);
    }
}