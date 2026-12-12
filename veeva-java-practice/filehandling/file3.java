package filehandling;
import java.io.File;
public class file3{
    public static void main(String[] args){
        File f1=new File("TestData");
        f1.mkdir();
        File f2=new File("TestData/Reports/Screenshots");
        f2.mkdirs();
        System.out.println(f2.getAbsolutePath());
        System.out.println(f2.isDirectory());
        String[] names = f1.list();
        if(names!=null){
            for(String name:names){
                System.out.println(name);
            }
        }
    }
}