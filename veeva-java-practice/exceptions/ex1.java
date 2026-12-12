package exceptions;

public class ex1 {
    public static void main(String[] args) {
        System.out.println("program started");
        try{
            int res = 10/0;
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by 0");
        }
        System.out.println("Program ended");
    }
}
