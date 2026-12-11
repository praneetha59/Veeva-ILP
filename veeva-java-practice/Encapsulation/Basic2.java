package Encapsulation;

class student{
    private int marks=95;
    private String name ="patrneetha";


    public String getName(){
        return name;
    }

    public int getMarks(){
        return marks;
    }
}
public class Basic2 {
    public static void main(String[] args) {
        student s = new student();
        System.out.println(s.getName());
        System.out.println(s.getMarks());
    }
}
