package inheritence;
class Animal {
    public String name = "tommy";
    String color = "orange";
    protected int age = 1;
    private int weight = 20;
    Animal(){
        System.out.println("Animal Constructor");
    }
    public void eat(){
        System.out.println("Animal is eating");
    }

    public void sound(){
        System.out.println("animal is barking");
    }
    public int getWeight(){
        return weight;
    }
    final void breathe(){
        System.out.println("Animal is breathing");
    }
    static void category(){
        System.out.println("Living being");
    }}
    class Cat extends Animal{
        String breed ="ginger";
        Cat(){
            super();
            System.out.println("Cat Constructor");
        }

        public void sound(){
            super.sound();
            System.out.println("cat meowing");

        }
        void Display(){
            System.out.println(name);
            System.out.println(age);
            System.out.println(color);
            System.out.println(getWeight());
            System.out.println(breed);

        }
    }
    public class ex1{
        public static void main(String[] args) {
            Cat c = new Cat();
            c.Display();
            System.out.println(c.age);
            System.out.println(c.breed);
            System.out.println(c.color);
            c.sound();


        }
    }

