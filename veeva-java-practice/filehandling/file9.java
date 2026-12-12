package filehandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class file9 {
    public static void main(String[] args) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("Employee.txt"))){
            bw.write("praneetha");
            bw.newLine();
            bw.write("praneetha");
            bw.newLine();
            bw.write("prameetha");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
