package parameterization;

import org.testng.annotations.Test;

public class ParalleLMethods {

    @Test
    void login() {
        System.out.println("Login: " + Thread.currentThread().getId());
    }

    @Test
    void search() {
        System.out.println("Search: " + Thread.currentThread().getId());
    }

    @Test
    void logout() {
        System.out.println("Logout: " + Thread.currentThread().getId());
    }
}
