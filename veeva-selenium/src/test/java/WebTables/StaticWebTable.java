
package WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class StaticWebTable {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        int total_rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        System.out.println("Total rows: " + total_rows);
        int total_columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
        System.out.println("Total columns: " + total_columns);

        String element = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[3]")).getText();
        System.out.println(element);

        // Read entire table

        for (int r = 2; r <= total_rows; r++) {
            for (int c = 1; c <= total_columns; c++) {
                String values = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[" + c + "]")).getText();
                System.out.print(values + "\t");
            }
            System.out.println();
        }

        // Print book name where author is Mukesh
        for (int i = 2; i <= total_rows; i++) {
            String auth = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[2]")).getText();
            if (auth.equals("Mukesh")) {
                String book = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[1]")).getText();
                System.out.println("Book written by Mukesh: " + book);
            }
        }

        driver.quit();
    }
}
