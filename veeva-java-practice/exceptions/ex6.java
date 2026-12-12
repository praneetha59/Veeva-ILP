package exceptions;
class Task{
    public void execute() throws InterruptedException{
        System.out.println("Task started");
        Thread.sleep(2000);
        System.out.println("task completed");
    }
}
public class ex6 {
    public static void main(String[] args) {
        Task t = new Task();
        try{
            t.execute();
        }catch(InterruptedException e){
            System.out.println(e.getMessage());

        }


    }
}
