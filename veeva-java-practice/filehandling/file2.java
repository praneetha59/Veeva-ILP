package filehandling;
import java.io.File;
import java.io.IOException;
public class file2 {
    public static void main(String[] args) {
        File f = new File("NewStudent.txt");
        try{
            if(f.createNewFile()){
                System.out.println("File created successfully");
            }else{
                System.out.println(("File already exists"));
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}
