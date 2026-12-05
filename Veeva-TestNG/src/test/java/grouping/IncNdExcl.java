package grouping;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IncNdExcl
{

    @Test(groups = "smoke")
    void login(){
        Assert.assertTrue(true);
        System.out.println("login");
    }

    @Test(groups = "regression")
    void search(){
        Assert.assertTrue(true);
        System.out.println("search");
    }

    @Test(groups="smoke")
    void addToCart(){
        Assert.assertTrue(true);
        System.out.println("Added to cart");
    }

    @Test(groups={"somke","regression"})
    void purchase(){
        Assert.assertTrue(true);
        System.out.println("pruchase");
    }


    @Test(groups="regression")
    void logOut(){
        Assert.assertTrue(true);
        System.out.println("log out");
    }



}
