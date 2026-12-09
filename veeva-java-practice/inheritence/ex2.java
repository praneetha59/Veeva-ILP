/*Create a class Employee with name, baseSalary and a method calculateSalary().
Create Manager (extends Employee) with an extra field bonus, and Developer (extends Employee) with overtimeHours and rate.
Override calculateSalary() in both subclasses and use super() in their constructors.
*/


package inheritence;

class Employee{
    String name;
    Double baseSalary;

    Employee(String name, double baseSalary){
        this.name=name;
        this.baseSalary = baseSalary;
    }

    double caluclateSalary(){
        return baseSalary;
    }
}
class Manager extends Employee{
    double bonus;
    Manager(String name, double baseSalary,double bonus){
        super(name,baseSalary);
        this.bonus=bonus;
    }

    double caluclateSalary(){
        return bonus+baseSalary;
    }
}


class Developer extends Employee{
    int overTime;
    double rate;
    Developer(String name, double baseSalary,int overTime,double rate) {
        super(name, baseSalary);
        this.overTime = overTime;
        this.rate = rate;
    }
        double caluclateSalary(){
            return baseSalary + (overTime * rate);
        }
    }
public class ex2 {
    public static void main(String[] args) {
        Manager m = new Manager("John", 50000, 10000);
        Developer d = new Developer("Alex", 40000, 10, 500);
        System.out.println(m.name + ": " + m.caluclateSalary());
        System.out.println(d.name + ": " + d.caluclateSalary());

    }

}
