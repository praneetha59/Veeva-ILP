package filehandling;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class file7 {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("Products.txt"))){
            String Line;
           while((Line = br.readLine())!=null){
                System.out.println(Line);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}

