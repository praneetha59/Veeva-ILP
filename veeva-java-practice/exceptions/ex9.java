package exceptions;
class InvalidAgeException extends RuntimeException{
    InvalidAgeException(String message){
        super(message);
    }
}
class Person{
    private int age;

    public void setAge(int age) throws InvalidAgeException{
        if(age>0){
            this.age = age;
        }else{
            throw new InvalidAgeException("Invalid age");
        }
    }
    public int getAge(){
        return age;
    }
}
public class ex9 {
    public static void main(String[] args) {
        Person p = new Person();
        p.setAge(20);
        System.out.println(p.getAge());
        try{
            p.setAge(-5);
        }catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        System.out.println(p.getAge());
    }
}
