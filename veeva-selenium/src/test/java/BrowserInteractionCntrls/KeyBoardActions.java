package BrowserInteractionCntrls;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class KeyBoardActions {

    public static void main(String[] args) throws Exception {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://text-compare.com/");
        driver.manage().window().maximize();

        WebElement textarea = driver.findElement(By.xpath("(//textarea[@id='inputText1'])[1]"));
        textarea.sendKeys("hi this is praneetha");

        Actions act = new Actions(driver);

        //cntrl a
        act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

        //CNTRL C
        act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

        //TAB
        act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();

        //CNTRL V
        act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

        Thread.sleep(3000);
        driver.quit();

    }

}


