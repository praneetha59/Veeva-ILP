package polymorphism;
class Animal{
    public void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("Dog barks");
    }
}
public class poly7 {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        Dog d = (Dog)a;
        d.bark();
        System.out.println(a instanceof Dog);
        System.out.println(a instanceof Animal);
    }
}

