package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HoverAction {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_ondblclick&utm_source=chatgpt.com");
        driver.manage().window().maximize();
        WebElement hovering = driver.findElement(By.xpath("//a[@id='menuButton']"));
        Actions act = new Actions(driver);
        act.click(hovering).perform();
        WebElement sub = driver.findElement(By.xpath("//a[@title='Save']"));
        act.moveToElement(sub).perform();
        WebElement orientation = driver.findElement(By.xpath("//a[@title='Change Orientaton']"));
        act.moveToElement(orientation).perform();

    }
}
