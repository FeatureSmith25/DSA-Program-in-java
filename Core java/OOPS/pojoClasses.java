// POJO = Plain Old Java Object
public class pojoClasses {
    
}
class sample{
    int x;
    String y;
    sample(int x, String y){

    }
    int getX(int x){
        return x;
    }
    void setX(int x){
        this.x=x;
    }
}
// pojo doesn't have hard core business logic framework
// Only can have
// --> getter/setter
// --> constructor
// --> variable(field)

//                         POJO
//                       /      \
//                      /        \
//                     /          \
//           Anemic model        Rich domain model
//          ->getter/setter      ->Business Logic
//          ->constructor         
//          ->Fields