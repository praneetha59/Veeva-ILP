package filehandling;
import java.io.FileWriter;
import java.io.IOException;
public class file4 {
    public static void main(String[] args) {
        try(FileWriter fw = new FileWriter("Employee.txt")){
            fw.write("Name : Praneetha\n");
            fw.write("Salary : 11.45LPA");
            System.out.println("Successfully written");
        }
        catch(IOException e ){
            System.out.println(e.getMessage());
        }
    }
}
