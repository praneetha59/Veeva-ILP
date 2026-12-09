/*
Create a class Person with name, age and a method getDetails() that returns a String.
Create Student (extends Person) with an extra field rollNo, and Teacher (extends Person) with an extra field subject.
Override getDetails() in both subclasses and use super() in their constructors
 */

package inheritence;
class Person {
   String name;
   int age;

   Person(String name, int age){
       this.name=name;
       this.age=age;
   }
   public String getDetails(){
        return name;
   }

}
class Student extends Person{
    int rollNo;
    Student(String name, int age,int rollNo){
        super(name,age);
        this.rollNo=rollNo;
    }
    public String getDetails(){
        return name+"hello";
    }

}
class Teacher extends Person{
    String subject;
    Teacher(String name, int age,String subject){
        super(name,age);
        this.subject=subject;
    }
    public String getDetails(){
        return subject;
    }

}

public class ex3 {
    public static void main(String[] args) {
        Student s = new Student("praneetha",10,4404);
        Teacher t = new Teacher("santhosh",25,"automation");
        System.out.println(s.name + ": " + s.getDetails());
        System.out.println(t.name + ": " + t.getDetails());

    }
}
