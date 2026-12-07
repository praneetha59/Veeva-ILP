package dataDrivenTesting;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVLoginTest {
    WebDriver driver;

    @BeforeMethod
    void setup(){
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test(dataProvider = "LoginData")
    void login(String username,String password){
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        System.out.println("tested");
    }

    @DataProvider(name= "LoginData")
    Object[][] getData() throws IOException {
        List<Object[]> list=new ArrayList<>();

        try(BufferedReader br = new BufferedReader( new FileReader("src/test/resources/LoginData.csv"))){
            br.readLine();
            String line;
            while((line=br.readLine())!=null){
                list.add(line.split(","));
            }
        }
        return list.toArray(new Object[0][]);
    }
   @AfterMethod
    void cleanup(){
        driver.quit();
   }

}
