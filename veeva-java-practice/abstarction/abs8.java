package abstarction;
interface Company{
    double BONUS=5000;
    void calculateSalary();
}
class EmployeeSalary implements Company{
    double salary;
    EmployeeSalary(double salary){
        this.salary=salary;
    }
    @Override
    public void calculateSalary(){
        System.out.println("Total salary: "+(salary+BONUS));
    }
}
public class abs8{
    public static void main(String[] args){
        EmployeeSalary e=new EmployeeSalary(30000);
        e.calculateSalary();
        System.out.println("Bonus: "+Company.BONUS);
    }
}