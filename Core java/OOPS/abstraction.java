public class abstraction{
    public static void main(String[] args) {
        Car car= new electricCar();
        car.start();
        car.accelerate();
        car.brake();
    }
}
abstract class Car{
    void start(){
        System.out.println("Car started");
    }
    abstract void accelerate();
    abstract void brake();
}
class fuelCar extends Car{
    void accelerate(){
        System.out.println("Fuel car is accelerating");
    }
    void brake(){
        System.out.println("Fuel car is stopping");
    }
}
class electricCar extends Car{
    void accelerate(){
        System.out.println("Electric car is accelerating");
    }
    void brake(){
        System.out.println("Electric car is stopping");
    }
}