package attributes;

import org.testng.annotations.Test;

public class invocationTimeOut {
    @Test(invocationCount = 3, invocationTimeOut=5000)
    void test() throws  InterruptedException{
        Thread.sleep(2000);
        System.out.println("test complted");
    }
}
