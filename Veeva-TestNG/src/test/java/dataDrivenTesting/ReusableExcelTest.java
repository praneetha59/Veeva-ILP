package dataDrivenTesting;
import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import Utilities.ExcelUtils;
import java.io.IOException;

public class ReusableExcelTest {
    WebDriver driver;
    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @Test(dataProvider = "ExcelData")
    void login(String username, String password,
               String expectedResult) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        String actualResult;

        if (driver.getCurrentUrl().contains("inventory.html")) {
            actualResult = "success";
        } else {
            actualResult = "failure";
        }
        /*
        If the cell is empty, it adds the value.
        If the cell already contains a value, it overwrites it.
        It does not insert a new column or shift existing columns.


        if (actualResult.equals(expectedResult)) {
            ExcelUtils.writeData(path, "Sheet1", row, 3, "PASS");
        } else {
            ExcelUtils.writeData(path, "Sheet1", row, 3, "FAIL");
        }*/
        Assert.assertEquals(actualResult, expectedResult);
    }
    @DataProvider(name = "ExcelData")
    Object[][] getData() throws IOException {
        return ExcelUtils.readData(
                "src/test/resources/LoginData.xlsx",
                "Sheet1");
    }
    @AfterMethod
    void close() {
        driver.quit();

    }
}