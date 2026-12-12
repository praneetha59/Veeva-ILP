package exceptions;

public class ex4 {
    public static void main(String[] args) {
        System.out.println("program started ");
        try {
            Thread.sleep(2000);
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
            //restroing that flag so other parts
            // of the program know that the thread
            // was interrupted
        }
        System.out.println("Program completed");

    }
}
