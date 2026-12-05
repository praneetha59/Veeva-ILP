package dependencies;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleDependencies {

    @Test
    void login(){
        Assert.assertTrue(true);
        System.out.println("logined inn");
        Assert.assertTrue(true);
    }

    @Test
    void search(){
        Assert.assertTrue(true);
        System.out.println("searching");

    }

    @Test(dependsOnMethods = {"login","search"})
    void logout(){
        Assert.assertFalse(true);
        System.out.println("logged out");
    }
}
