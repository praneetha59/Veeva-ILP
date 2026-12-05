package assertions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {

    @Test
    void test(){
        System.out.println("testing...");
        System.out.println("testing...");
        SoftAssert as = new SoftAssert();
        as.assertEquals(1,2);
        System.out.println("testing...");
        System.out.println("testing...");
        as.assertAll();
    }
}
