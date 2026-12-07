package attributes;

import org.testng.annotations.Test;

public class TimeoutDemo {

    @Test(timeOut = 2000)
    void test() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("passed");
    }
}