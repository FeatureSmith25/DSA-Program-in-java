public class callByReference {
    public static void main(String[] args) {
        number n1= new number(4, 5);

        System.out.println(n1.x+" "+n1.y);

        addTen(n1);

        System.out.println(n1.x+" "+n1.y);
    }
    static  void addTen(number n){
        n.x=n.x+10;
        n.y=n.y+10;
    }
}
class number{
    int x;
    int y;
    number(int x, int y){
        this.x=x;
        this.y=y;
    }
}
