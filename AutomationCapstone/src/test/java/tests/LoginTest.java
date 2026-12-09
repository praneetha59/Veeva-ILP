package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    LoginPage lp;

    @BeforeMethod
    public void initializePage() {
        lp = new LoginPage(driver);
    }
    @Test
    public void validLogin() {
        lp.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
    @Test
    public void invalidLogin() {lp.login("wrong_user", "wrong_pass");

        Assert.assertTrue(lp.getErrorMessage().contains("Username and password do not match"));
    }

    @Test
    public void emptyUsername() {
        lp.login("", "secret_sauce");
        Assert.assertTrue(lp.getErrorMessage().contains("Username is required"));
    }
}