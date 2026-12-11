package polymorphism;
class Em{
    String name;
    int id;
    double salary;

    Em(){
        id=101;
        name="praneetha";
        salary=0;
    }
    Em(String name,int id){
        this.name=name;
        this.id=id;
        this.salary=24000;
    }
    Em(String name,int id,double salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    public void Display(){
        System.out.println(name+id+salary);
    }
}
public class poly3 {
    public static void main(String[] args) {
        Em e = new Em();
        Em e1= new Em("Praneetha",101);
        Em e2 = new Em("Priya",5000,30000);
        e.Display();
        e1.Display();
        e2.Display();
    }
}
