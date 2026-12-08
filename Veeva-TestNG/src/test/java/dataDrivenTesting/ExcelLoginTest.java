package dataDrivenTesting;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelLoginTest {
    WebDriver driver;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

    }

    @Test(dataProvider = "ExcelData")
    void login(String username, String password, String Expectedres) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        String actualResult;
        if (driver.getCurrentUrl().contains("inventory.html")) {
            actualResult = "success";
        } else {
            actualResult = "failure";
        }

        Assert.assertEquals(actualResult, Expectedres);
    }

    @DataProvider(name = "ExcelData")
    Object[][] getData() throws IOException {
        FileInputStream file = new FileInputStream("src/test/resources/LoginData.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheetAt(0);
        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rows][cols];
        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
            }
        }
        workbook.close();
        file.close();
        return data;
    }
@AfterMethod()
 void cleanup(){
        driver.quit();


}

}
