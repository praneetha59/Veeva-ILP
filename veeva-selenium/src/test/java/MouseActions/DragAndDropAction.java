package MouseActions;
import org.openqa.selenium. By;
import org. openqa. selenium. WebDriver;
import org. openqa. selenium. WebElement;
import org. openqa. selenium. chrome. ChromeDriver;
import org. openqa. selenium. interactions. Actions;

public class DragAndDropAction {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://jqueryui.com/droppable/?utm_source=chatgpt.com");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        Actions act = new Actions(driver);
        driver.switchTo().frame(0);

        WebElement rome = driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement italy = driver.findElement(By.xpath("//div[@id='droppable']"));
        act.dragAndDrop(rome, italy).perform();
        Thread.sleep(2000);

        driver.quit();

    }

}