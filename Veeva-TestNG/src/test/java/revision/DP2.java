import org.testng.annotations.*;
import java.io.*;
import java.util.*;

public class DP2 {

    @DataProvider(name = "LoginData")
    public Iterator<Object[]> getData() throws IOException {

        List<Object[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("src/test/resources/LoginData.csv"))) {
            br.readLine(); // Skip header

            String line;

            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        }

        return data.iterator();
    }

    @Test(dataProvider = "LoginData")
    public void loginTest(String username, String password) {
        System.out.println(username + " " + password);
    }
}
