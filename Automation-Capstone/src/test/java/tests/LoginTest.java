package tests;
import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ExcelReader;
import org.testng.Assert;

import java.io.IOException;
import java.time.Duration;

public class LoginTest extends BaseTest {
    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws IOException {
        String filePath = "C:\\\\Users\\\\hp\\\\IdeaProjects\\\\Veeva-ILP\\\\Automation-Capstone\\\\src\\\\test\\\\resources\\\\TestData (1).xlsx";
        return ExcelReader.readExcel(filePath, "Login");
    }
    @Test(dataProvider = "LoginData")
    public void verifyLogin(String testCaseId, String prioriy, String scenario, String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        System.out.println("Test Case" + testCaseId);
        System.out.println("Scenario" + scenario);

        if (expectedResult.contains("Product page is displayed")) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(d -> d.getCurrentUrl().contains("inventory.html"));
            Assert.assertTrue(driver.getCurrentUrl().contains("invetory.html"), "Login successful");

        } else {
            String actualError = driver.findElement(
                    By.cssSelector("h3[data-test='error']")
            ).getText().toLowerCase();

            if (expectedResult.contains("Username-required")) {
                Assert.assertTrue(
                        actualError.contains("username is required")
                );
            } else if (expectedResult.contains("Password-required")) {

                Assert.assertTrue(
                        actualError.contains("password is required")
                );
            } else if (expectedResult.contains("locked-out")) {

                Assert.assertTrue(
                        actualError.contains("locked out")
                );
            } else {
                Assert.assertTrue(
                        actualError.contains("do not match"),
                        "Invalid login error was not displayed"
                );
            }

        }
    }
}