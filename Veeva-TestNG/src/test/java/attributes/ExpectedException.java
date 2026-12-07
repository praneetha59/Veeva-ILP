package attributes;

import org.testng.annotations.Test;

public class ExpectedException {
    @Test(expectedExceptions = ArithmeticException.class)
    void Test(){
        int a = 10/0;
    }
}
