package Encapsulation;
class Employees{
    private String name;
    private double salary;

    Employees(String name,double salary){
        this.name= name;
        this.salary=salary;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        if(salary>0){
            this.salary=salary;
        }else{
            System.out.println("Invalid salary");
        }
    }

}
public class Basic6 {
    public static void main(String[] args) {
        Employees e = new Employees("Praneetha",25000);
        System.out.println(e.getSalary());
        e.setSalary(50000.0);
        System.out.println(e.getSalary());
        e.setSalary(-10000);
        System.out.println(e.getSalary());

    }
}
