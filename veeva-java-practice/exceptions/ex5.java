package exceptions;


public class ex5 {
    public static void main(String[] args) {
        int age = 15;
        try {
            if (age < 18) {
                throw new IllegalArgumentException("Not eleigible");
            } else {

                System.out.println("eligible to vote");
            }
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
