package dependencies;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AlwaysRun {

    @Test
    void login() {
        Assert.assertTrue(false);
        System.out.println("Logged in");
    }

    @Test(dependsOnMethods = "login")
    void search() {
        Assert.assertTrue(true);
        System.out.println("Searching");
    }

    @Test(dependsOnMethods = "login", alwaysRun = true)
    void logout() {
        Assert.assertTrue(true);
        System.out.println("Logged out");
    }
}