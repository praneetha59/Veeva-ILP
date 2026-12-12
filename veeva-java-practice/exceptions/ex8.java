package exceptions;
class InvalidMarksException extends Exception{
    InvalidMarksException(String mess){
        super(mess);
    }
}
class Stundent{
    private int marks;
    public void setMarks(int marks) throws InvalidMarksException{
        if(marks>=0 && marks <=100){
            this.marks = marks;
        }else{
            throw new InvalidMarksException("Invalid marks");

        }
    }
    public int getMarks(){
        return marks;
    }

}
public class ex8 {
    public static void main(String[] args) {
        Stundent s = new Stundent();
        try{
            s.setMarks(150);
            System.out.println(s.getMarks());

        }catch(InvalidMarksException e){
            System.out.println(e.getMessage());

        }
        System.out.println(s.getMarks());

    }
}
