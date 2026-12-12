package filehandling;
import java.io.FileWriter;
import java.io.IOException;
public class file5{
    public static void main(String[] args){
        try(FileWriter fw=new FileWriter("Student.txt",true)){
            fw.write("Grade: A\n");
            System.out.println("Data appended successfully");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
/*
Syntax	Behaviour
"new FileWriter(""Student.txt"")"	Overwrites existing content
"new FileWriter(""Student.txt"",false)"	Overwrites existing content
"new FileWriter(""Student.txt"",true)"	Appends new content
 */