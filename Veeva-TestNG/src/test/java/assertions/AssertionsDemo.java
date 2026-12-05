package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
    @Test
    void testTitle(){
        String actual ="opencart";
        String expected= "opencart";
        Assert.assertEquals(actual,expected);
    }
}
