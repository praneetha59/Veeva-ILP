package BrowserInteractionCntrls;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sliders {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        driver.manage().window().maximize();
        Actions act = new Actions(driver);
        WebElement min_ele = driver.findElement(By.xpath("(//div[@id='slider-range']//span[contains(@class,'ui-slider-handle')])[1]"));
        System.out.println("location of minimum slider is: "+min_ele.getLocation());
        act.dragAndDropBy(min_ele,100,0).perform();
        WebElement max_ele = driver.findElement(By.xpath("(//div[@id='slider-range']//span[contains(@class,'ui-slider-handle')])[2]"));        //System.out.println("location of maximum slider is: "+max_ele.getLocation());
        act.dragAndDropBy(max_ele,-100,0).perform();
        driver.quit();
    }
}
