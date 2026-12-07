package attributes;

import org.testng.annotations.Test;

import java.nio.channels.InterruptedByTimeoutException;

public class TimeoutDemo {
    @Test(timeOut(2000))
    void test() throws InterruptedByTimeoutException {
        Thread.sleep(3000);
        System.out.println("passed");
    }
}
