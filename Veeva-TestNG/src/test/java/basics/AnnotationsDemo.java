package basics;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo {

    @BeforeMethod
    void login(){
        System.out.println("login");
    }

    @Test(priority=1)
    void search(){
        System.out.println("search");
    }

    @Test(priority=2)
    void AdvSreach(){
        System.out.println("advserach");
    }

    @AfterMethod
    void logout(){
        System.out.println("logout");
    }

}
