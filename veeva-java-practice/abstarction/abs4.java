package abstarction;
abstract class Employee{
    String name;
    double salary;
    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    abstract void work();
    void display(){
        System.out.println(name+" "+salary);
    }
}
class Developer extends Employee{
    Developer(String name,double salary){
        super(name,salary);
    }
    @Override
    void work(){
        System.out.println("Developer is coding");
    }
}
class Tester extends Employee{
    Tester(String name,double salary){
        super(name,salary);
    }
    @Override
    void work(){
        System.out.println("Tester is testing");
    }
}
public class abs4{
    public static void main(String[] args){
        Employee e;
        e=new Developer("Rahul",50000);
        e.display();
        e.work();
        e=new Tester("Priya",40000);
        e.display();
        e.work();
    }
}