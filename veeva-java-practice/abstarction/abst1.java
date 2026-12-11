package abstarction;
abstract class Vehicle{
    abstract void start();
}
class Car extends Vehicle{
    @Override
    public void start() {
        System.out.println("car starts with a key");
    }
}
class Bike extends Vehicle{
    @Override
    public void start() {
        System.out.println("Bike starts with button");
    }
}

public class abst1 {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        Vehicle v1 = new Car();
        v.start();
        v1.start();

    }
}
