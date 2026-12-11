package Encapsulation;

class InvalidSalaryException extends Exception{
    InvalidSalaryException(String message){
        super(message);
    }
}
class EmployeeAccount{
    private final String employeeId;
    private String name;
    private double salary;
    private String password;

    EmployeeAccount(String employeeId,String name,double salary,String password) throws InvalidSalaryException{
        this.employeeId=employeeId;
        this.name=name;
        this.password=password;
        if(salary>0){
            this.salary=salary;
        }else{
            throw new InvalidSalaryException("Invalid salary");
        }
    }
    public String getEmployeeId(){
        return employeeId;
    }

    public String getName(){
        return name;
    }

    public double getSalary(){
        return salary;
    }

    public void setName(String name){
        this.name=name;
    }
    public void setSalary(double salary) throws InvalidSalaryException{
        if(salary>0){
            this.salary=salary;
        }else{
            throw new InvalidSalaryException("Invalid salary");
        }
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void incrementSalary(double amount) throws InvalidSalaryException{
        if(amount>0){
            this.salary=this.salary+amount;
        }else{
            throw new InvalidSalaryException("Invalid increment");
        }
    }

    public boolean verifyPassword(String password){
        return this.password.equals(password);
    }
}

public class Basic9{
    public static void main(String[] args){
        try{
            EmployeeAccount emp=new EmployeeAccount("EMP101","Praneetha",25000,"abc123");
            System.out.println(emp.getEmployeeId());
            System.out.println(emp.getName());
            System.out.println(emp.getSalary());
            emp.setName("Priya");
            System.out.println(emp.getName());
            emp.setSalary(30000);
            System.out.println(emp.getSalary());
            emp.incrementSalary(5000);
            System.out.println(emp.getSalary());
            emp.setPassword("xyz123");
            System.out.println(emp.verifyPassword("abc123"));
            System.out.println(emp.verifyPassword("xyz123"));

            try{
                emp.setSalary(-5000);
            }catch(InvalidSalaryException e){
                System.out.println(e.getMessage());
            }

            System.out.println(emp.getSalary());
        }catch(InvalidSalaryException e){
            System.out.println(e.getMessage());
        }
    }
}