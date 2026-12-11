package Encapsulation;

class Stud {
    private String name;
    private int marks;

    public void SetName(String name ){
        this.name=name;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }

    public void Display(){
        System.out.println(name);
        System.out.println(marks);
    }
}
public class Basic4 {
    public static void main(String[] args) {
        Stud s = new Stud();
        s.SetName("praneetha");
        s.setMarks(50);
        s.Display();
    }
}
