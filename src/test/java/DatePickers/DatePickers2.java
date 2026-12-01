package DatePickers;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickers2 {
     public static void main(String[] args) {
         WebDriver driver = new ChromeDriver();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         driver.get("https://web-locators-static-site-qa.vercel.app/Calendar");
         driver.manage().window().maximize();

           //input DOB
         String requiredYear = "2021";
         String requiredMonth = "June";


        }

    }
