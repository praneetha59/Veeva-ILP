package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrangeHrmTest {

    WebDriver driver;
     @Test(priority = 1)
     void open(){
         driver = new ChromeDriver();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         driver.get("https://www.saucedemo.com/?utm_source=chatgpt.com");
         driver.manage().window().maximize();
     }

     @Test(priority=2)
     void login(){
         driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
         driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");

     }

     @Test(priority = 3)
     void close() throws Exception{
         Thread.sleep(3000);
         driver.quit();
     }


}
