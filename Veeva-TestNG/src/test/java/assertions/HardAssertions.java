package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
    @Test
    void check(){
        //Assert.assertEquals("123","opps");
        Assert.assertEquals("praneetha","praneetha");

        Assert.assertNotEquals("hello","hii");
        //Assert.assertNotEquals("veeva","veeva");

        Assert.assertTrue(1==1);
        //Assert.assertTrue(1==2);

        //Assert.assertFalse(1==1);
        Assert.assertFalse(2==1);

    }
}
