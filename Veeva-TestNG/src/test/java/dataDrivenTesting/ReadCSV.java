package dataDrivenTesting;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadCSV {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new FileReader("src/test/resources/LoginData.csv"));
        br.readLine();
        String line;
        while((line=br.readLine())!=null){
            String[] data = line.split(",");
            System.out.println(data[0]+" "+data[1]);
        }
        br.close();
    }
}
