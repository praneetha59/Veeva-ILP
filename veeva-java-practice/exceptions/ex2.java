package exceptions;

public class ex2 {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            System.out.println("Program started");
            System.out.println(arr[9]);
            int res = 10/0;
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("error");
        }
        catch (ArithmeticException e){
            System.out.println("invalid syntax");
            System.out.println(e.getMessage());
        }
    }
}
