
package Tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class LoginTests {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Create LoginPage object
        LoginPage lp = new LoginPage(driver);

        // Enter Username
        lp.enterUsername("standard_user");

        // Enter Password
        lp.enterPassword("secret_sauce");

        // Click Login
        lp.clickLogin();

        Thread.sleep(3000);

        System.out.println("Login Successful");

        // Close Browser
        driver.quit();
    }
}
