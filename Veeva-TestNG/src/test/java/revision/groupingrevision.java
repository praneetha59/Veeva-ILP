package revision;
import org.testng.annotations.Test;

public class groupingrevision {
    @Test(groups = "smoke")
    public void verifyTitle(){
        System.out.println("Title verified");
    }
    @Test(groups = {"smoke","regression"})
    public void verifyLogin(){
        System.out.println("Login verified");
    }
    @Test(groups = "regression")
    public void verifyProducts(){
        System.out.println("Products verified");
    }
    @Test(groups = "regression")
    public void verifyCart(){
        System.out.println("Cart verified");
    }
    @Test(groups = "sanity")
    public void verifyLogout(){
        System.out.println("Logout verified");
    }
}