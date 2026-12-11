package Encapsulation;
class Employee{
    private String name;

    public void setName(String name){
        this.name = name;
    }
    public void display(){
        System.out.println(name);
    }
}

public class Basic3 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setName("parneetha");
        e.display();
    }
}
