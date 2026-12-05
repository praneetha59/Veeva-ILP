package Pack;

import org.testng.annotations.*;

public class Class1 {

    @BeforeTest
    void login() {
        System.out.println("Login");
    }

    @Test
    void search() {
        System.out.println("Search");
    }

    @AfterTest
    void logout() {
        System.out.println("Logout");
    }
}