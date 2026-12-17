import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserTest {
    @Test
    public void launchBrowser() {
        String browser = System.getProperty("browser");
        WebDriver driver;
        if ("chrome".equals(browser)) {
            driver = new ChromeDriver();
        } else if ("edge".equals(browser)) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Invalid browser");
        }
        try {
            driver.get("https://www.saucedemo.com/");
            System.out.println(driver.getTitle());
        } finally {
            driver.quit();
        }
    }
}