package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/buttons?utm_source=chatgpt.com");
        driver.manage().window().maximize();
        WebElement doubleClick = driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
        Actions act = new Actions(driver);
        act.doubleClick(doubleClick).perform();
    }
}
