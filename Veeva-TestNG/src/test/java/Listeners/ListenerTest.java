package Listeners;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ListenerTest {
    @Test(priority = 1)
    void login() {
        System.out.println("Executing login");
        Assert.assertTrue(true);
    }
    @Test(priority = 2)
    void search() {
        System.out.println("Executing search");
        Assert.assertTrue(false);
    }
}