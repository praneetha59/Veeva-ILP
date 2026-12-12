package exceptions;
import com.sun.jdi.PathSearchingVirtualMachine;

import java.io.FileReader;
import java.io.IOException;
public class ex11 {
    public static void main(String[] args) {
        try(FileReader fr = new FileReader("data.txt")){
            System.out.println("file opened");
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }

}
