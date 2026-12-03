public class interfaces{
    public static void main(String[] args) {
        Car c1=new electricCar();
        c1.start();
    }
}
interface Car{
    void start();
    void accelerate();
    void brake();
}
class fuelCar implements Car{

    public void start(){
        System.out.println("Fuel car is started");
    }
    public void accelerate(){
        System.out.println("Fuel car is accelerating");
    }
    public void brake(){
        System.out.println("Fuel car is stopping");
    }
}
class electricCar implements Car{
    public void start(){
        System.out.println("Electric car is started");
    }
    public void accelerate(){
        System.out.println("Electric car is accelerating");
    }
    public void brake(){
        System.out.println("Electric car is stopping");
    }
}