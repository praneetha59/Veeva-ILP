package filehandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class file11 {
    public static void main(String[] args) {
        try{
            Path p = Path.of("StudentData.csv");
            List<String> lines = Files.readAllLines(p);
            for(int i=1;i<lines.size();i++){
                String[] data = lines.get(i).split(",");
                System.out.println("Name:"+data[0]);
                System.out.println("Age:"+data[1]);
                System.out.println("Marks"+data[2]);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}
