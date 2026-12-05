package dependencies;
import org.testng.Assert;
import org.testng.annotations.Test;
public class MethodDependency {
    @Test
    void Login(){
        Assert.assertTrue(true);
        System.out.println("Login successful");
    }
    @Test(dependsOnMethods = "Login")
    void search(){
        Assert.assertTrue(true);
        System.out.println("Search Succesfull");
    }
    @Test(dependsOnMethods = "search")
    void Logout(){
        Assert.assertTrue(true);
        System.out.println("LogOut successfull");
    }
}
