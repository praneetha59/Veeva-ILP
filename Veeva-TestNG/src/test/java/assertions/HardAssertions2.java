package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions2 {

    @Test(priority = 1)
    void checkEquals1() {
        Assert.assertEquals("123", "oops");
    }

    @Test(priority = 2)
    void checkEquals2() {
        Assert.assertEquals("praneetha", "praneetha");
    }

    @Test(priority = 3)
    void checkNotEquals1() {
        Assert.assertNotEquals("hello", "hii");
    }

    @Test(priority = 4)
    void checkNotEquals2() {
        Assert.assertNotEquals("veeva", "veeva");
    }

    @Test(priority = 5)
    void checkTrue1() {
        Assert.assertTrue(1 == 1);
    }

    @Test(priority = 6)
    void checkTrue2() {
        Assert.assertTrue(1 == 2);
    }

    @Test(priority = 7)
    void checkFalse1() {
        Assert.assertFalse(1 == 1);
    }

    @Test(priority = 8)
    void checkFalse2() {
        Assert.assertFalse(2 == 1);
    }
}