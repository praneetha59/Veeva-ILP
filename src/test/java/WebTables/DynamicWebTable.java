package WebTables;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class DynamicWebTable {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jstestingacademy.co.in/qa-demo/elements/web-tables.html");
        driver.manage().window().maximize();
        // count rows and columns
        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@id='records-body']/tr"));
        System.out.println(rows.size());
        List<WebElement> cols = driver.findElements(By.xpath("//thead//th"));
        System.out.println(cols.size());
        // retrieving data from table
        for(int r = 1; r <= rows.size(); r++) {
            List<WebElement> col = driver.findElements(By.xpath("//tbody[@id='records-body']/tr["+r+"]/td"));
            for(int c = 1; c <= col.size(); c++) {
                String data = driver.findElement(By.xpath("//tbody[@id='records-body']/tr["+r+"]/td["+c+"]")).getText();
                System.out.print(data + " ");
            }
            System.out.println();
        }
        // retrieve a particular column
        int column = 4;
        for(int r = 1; r <= rows.size(); r++) {
            String data = driver.findElement(By.xpath("//tbody[@id='records-body']/tr["+r+"]/td["+column+"]")).getText();
            System.out.println(data);
        }
        // retrieving a particular cell
        int row = 3;
        int columnss = 2;
        String data = driver.findElement(By.xpath("//tbody[@id='records-body']/tr["+row+"]/td["+columnss+"]")).getText();
        System.out.println(data);
        // pagination - count total pages
        int totalPages = 1;
        WebElement next = driver.findElement(By.xpath("//button[text()='Next']"));
        while(next.isEnabled()) {
            next.click();
            totalPages++;
            next = driver.findElement(By.xpath("//button[text()='Next']"));

        }
        System.out.println("Total Pages: " + totalPages);
        // returning to first page
        WebElement previous = driver.findElement(By.xpath("//button[text()='Previous']"));
        while(previous.isEnabled()) {
            previous.click();
            previous = driver.findElement(By.xpath("//button[text()='Previous']"));
        }
        // retrieving data from all pages
        for(int p = 1; p <= totalPages; p++) {
            System.out.println("Page Number: " + p);
            rows = driver.findElements(By.xpath("//tbody[@id='records-body']/tr"));
            for(int r = 1; r <= rows.size(); r++) {
                List<WebElement> col = driver.findElements(By.xpath("//tbody[@id='records-body']/tr["+r+"]/td"));
                for(int c = 1; c <= col.size(); c++) {
                    String value = driver.findElement(By.xpath("//tbody[@id='records-body']/tr["+r+"]/td["+c+"]")).getText();
                    System.out.print(value + " ");
                }
                System.out.println();
            }
            if(p < totalPages) {
                driver.findElement(By.xpath("//button[text()='Next']")).click();
            }
        }
        driver.quit();
    }
}