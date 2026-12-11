package polymorphism;
class Vehicles {
    public void start() {
        System.out.println("vehicle starts");
    }
}
    class Car extends Vehicles{
        @Override
        public void start(){
            System.out.println("Car starts with a key");
        }

    }
    class Bike extends Vehicles{
        @Override
        public void start(){
            System.out.println("Bike starts with a button");
        }
    }

public class Poly4 {
    public static void main(String[] args) {
        Vehicles v = new Vehicles();
        Car c = new Car();
        Bike b = new Bike();
        v.start();
        c.start();
        b.start();

    }

}
