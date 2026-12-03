package JavaScriptExecutors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Scrolling {
    public static void main(String[] args) throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.countries-ofthe-world.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        Thread.sleep(2000);

        //some pixels
        js.executeScript("window.scrollBy(0,500)");
        System.out.println(js.executeScript("return window.pageYOffset;"));
        Thread.sleep(2000);


        //till some element
        WebElement el = driver.findElement(By.xpath("//ul[3]//li[6]"));
        js.executeScript("arguments[0].scrollIntoView()",el);
        System.out.println(js.executeScript("return window.pageYOffset;"));
        Thread.sleep(2000);


        //end of pagee
        //js.executeScript("window.scrollBy(0,doccument.body.scrollHeight)");
        //System.out.println(js.executeScript("return window.pageYOffset;"));


        //initial position
        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        Thread.sleep(2000);
        driver.quit();

    }
}
