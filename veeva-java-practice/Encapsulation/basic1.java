package Encapsulation;

class Student{
    private String  name = "Praneetha";
    public void Display(){
        System.out.println(name);
    }
}
public class basic1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.Display();
    }

}
