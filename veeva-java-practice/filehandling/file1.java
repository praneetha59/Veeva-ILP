package filehandling;
import java.io.File;
public class file1 {
    public static void main(String[] args) {
        File f = new File("data.txt");
        System.out.println(f.getName());
        System.out.println(f.getAbsolutePath());
        System.out.println(f.exists());
        System.out.println(f.length());
        System.out.println(f.canRead());//chacks reading permission
        System.out.println(f.canWrite());//checks writing permission
        System.out.println(f.isFile());
        System.out.println(f.isDirectory());
    }

}
