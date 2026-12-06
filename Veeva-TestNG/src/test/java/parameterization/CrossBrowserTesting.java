package parameterization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
    WebDriver driver;

    @BeforeTest
    @Parameters({"browser"})
    void open (String Browser){
        switch(Browser){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
           /*case "edge":
                driver= new EdgeDriver();
                break;*/
            default:
                throw new IllegalArgumentException("Invalid browser");
        }

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }
    @Test
    void login() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @AfterClass
    void close() {
        driver.quit();
    }

}
