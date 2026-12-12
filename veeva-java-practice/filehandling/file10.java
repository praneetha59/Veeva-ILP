package filehandling;
import java.io.*;
import java.util.Scanner;
public class file10{
    public static void main(String[] args){
        File f=new File("Student.txt");

        //Reading files
        try(Scanner sc=new Scanner(f)){
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
            return;
        }

        //Copying files
        File copy=new File("Copy.txt");
        File renamed=new File("NewStudent.txt");
        if(copy.exists() || renamed.exists()){
            System.out.println("Copy or destination already exists");
            return;
        }
        try(FileInputStream fis=new FileInputStream(f);
            FileOutputStream fos=new FileOutputStream(copy)){
            int data;
            while((data=fis.read())!=-1){
                fos.write(data);
            }
            System.out.println("File copied successfully");
        }catch(IOException e){
            System.out.println(e.getMessage());
            return;
        }

        //Renaming files
        if(copy.renameTo(renamed)){
            System.out.println("File renamed successfully");

            //Deleting files
            if(renamed.delete()){
                System.out.println("File deleted successfully");
            }else{
                System.out.println("Deletion failed");
            }
        }else{
            System.out.println("Renaming failed");
        }
    }
}