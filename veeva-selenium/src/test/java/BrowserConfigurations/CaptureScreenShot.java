package BrowserConfigurations;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
public class CaptureScreenShot {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");

        TakesScreenshot ts = (TakesScreenshot) driver;

        // Full browser screenshot
        File source = ts.getScreenshotAs(OutputType.FILE);
        File target = new File(System.getProperty("user.dir") + "/src/test/java/Screenshots/fullPage.png");
        boolean res= source.renameTo(target);
        System.out.println(res);

        // Particular element screenshot
        WebElement inshot = driver.findElement(By.xpath("//h2[normalize-space()='Available Examples']"));
        File elementSource = inshot.getScreenshotAs(OutputType.FILE);
        File elementTarget = new File(System.getProperty("user.dir") + "/src/test/java/Screenshots/inshot.png");
        elementSource.renameTo(elementTarget);

        driver.quit();
    }
}