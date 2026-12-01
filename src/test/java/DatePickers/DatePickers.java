
package DatePickers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.time.Month;
import java.util.List;

public class DatePickers {

    static void SelectDate(WebDriver driver, String month, String year, String date) {
        int targetYear = Integer.parseInt(year);
        int targetMonth = Month.valueOf(month.toUpperCase()).getValue();

        while (true) {
            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

            int currentYearValue = Integer.parseInt(currentYear);
            int currentMonthValue = Month.valueOf(currentMonth.toUpperCase()).getValue();

            if (currentYearValue == targetYear && currentMonthValue == targetMonth) {
                break;
            }

            if (currentYearValue < targetYear || (currentYearValue == targetYear && currentMonthValue < targetMonth)) {
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
            } else {
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
            }
        }

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));

        for (WebElement dt : allDates) {
            if (dt.getText().equals(date)) {
                dt.click();
                break;
            }
        }
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        driver.switchTo().frame(0);

        driver.findElement(By.id("datepicker")).click();

        SelectDate(driver, "March", "2027", "3");

        driver.findElement(By.id("datepicker")).click();

        SelectDate(driver, "October", "2022", "10");

    }
}
