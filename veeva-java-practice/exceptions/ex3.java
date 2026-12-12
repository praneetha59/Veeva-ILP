package exceptions;

public class ex3 {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[10]);
            int res = 10/0;
        }
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
            System.out.println("Exception occured");
        }
        finally {
            System.out.println("finally block executed");
        }
        System.out.println("program completed");
    }
}
