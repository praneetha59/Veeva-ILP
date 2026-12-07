package attributes;

import org.testng.annotations.Test;

public class TestAttributes {
    @Test(priority= 1)
    void open(){
        System.out.println("opening");
    }

    @Test(priority = 2,invocationCount = 3)
    void Login(){
        System.out.println("logging");
    }

    @Test(priority=3,enabled=false)
    void Serach(){
        System.out.println("searching");
    }

    @Test(priority=4,description="verify logout")
    void logout(){
        System.out.println("logged out");
    }
}
