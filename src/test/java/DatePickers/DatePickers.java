package DatePickers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickers {


    static void SelectFutureDate(WebDriver driver,String month,String year,String date){
        while(true) {
            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

            if(currentYear.equals(year) && currentMonth.equals(month)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
        }

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar' ]//tbody//tr/td//a"));
        for(WebElement dt: allDates){
            if(dt.getText().equals(date)){
                dt.click();
                break;
            }
        }
    }

    static void SelectPastDate(WebDriver driver,String month,String year,String date){
        while(true) {
            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

            if(currentYear.equals(year) && currentMonth.equals(month)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
        }

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar' ]//tbody//tr/td//a"));
        for(WebElement dt: allDates){
            if(dt.getText().equals(date)){
                dt.click();
                break;
            }
        }
    }

    public static void main(String[] args) throws Exception{
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        driver.switchTo().frame(0);
        //driver.findElement(By.id("datepicker")).sendKeys("3/10/2026");
        Thread.sleep(3000);
        driver.findElement(By.id("datepicker")).click();
        String year = "2025";
        String month = "March";
        String date= "3";
        Thread.sleep(3000);

        SelectFutureDate(driver,"March","2027","3");
        driver.findElement(By.id("datepicker")).click();
        SelectPastDate(driver,"October","2022","10");
    }
}
