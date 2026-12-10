package tests;
import base.BaseTest;
import pages.LoginPage;
import pages.productsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class productsTests extends BaseTest {
    LoginPage loginPage;
    productsPage pdpage;
    @BeforeMethod
    public void loginSetup(){
        loginPage = new LoginPage(driver);
        pdpage = new productsPage(driver);
        loginPage.login("standard_user","secret_sauce");
    }
    @Test
    public void verifyProductsPage(){
        String actualUrl = pdpage.getUrl();
        String expectedUrl = "inventory.html";
        Assert.assertTrue(actualUrl.contains(expectedUrl));
    }
    @Test
    public void verifyProductCount(){
        int count = pdpage.ProductCount();
        int expcount = 6;
        Assert.assertEquals(count,expcount);
    }
    @Test
    public void verifyProductsHeading(){
        boolean actualheading = pdpage.isProductsHeadingDisplayed();
        Assert.assertTrue(actualheading);
    }
    @Test
    public void verifyNameAscending(){
        pdpage.sortProducts("Name (A to Z)");
        List<String> actual = pdpage.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual,expected);
    }
    @Test
    public void verifyNameDescending(){
        pdpage.sortProducts("Name (Z to A)");
        List<String> actual = pdpage.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected,Collections.reverseOrder());
        Assert.assertEquals(actual,expected);
    }
    @Test
    public void verifyPriceAscending(){
        pdpage.sortProducts("Price (low to high)");
        List<Double> actual = pdpage.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual,expected);
    }
    @Test
    public void verifyPriceDescending(){
        pdpage.sortProducts("Price (high to low)");
        List<Double> actual = pdpage.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected,Collections.reverseOrder());
        Assert.assertEquals(actual,expected);
    }
    @Test
    public void verifyBackpack(){
        pdpage.ClickProduct("Sauce Labs Backpack");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Sauce Labs Backpack");
    }
    @Test
    public void verifyBikeLight(){
        pdpage.ClickProduct("Sauce Labs Bike Light");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Sauce Labs Bike Light");
    }
    @Test
    public void verifyBoltTShirt(){
        pdpage.ClickProduct("Sauce Labs Bolt T-Shirt");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Sauce Labs Bolt T-Shirt");
    }
    @Test
    public void verifyFleeceJacket(){
        pdpage.ClickProduct("Sauce Labs Fleece Jacket");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Sauce Labs Fleece Jacket");
    }
    @Test
    public void verifyOnesie(){
        pdpage.ClickProduct("Sauce Labs Onesie");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Sauce Labs Onesie");
    }
    @Test
    public void verifyRedTShirt(){
        pdpage.ClickProduct("Test.allTheThings() T-Shirt (Red)");
        String actual = pdpage.getProductName();
        Assert.assertEquals(actual,"Test.allTheThings() T-Shirt (Red)");
    }
    @Test
    public void verifyProductPrice(){
        pdpage.ClickProduct("Sauce Labs Backpack");
        double actual = pdpage.getProductPrice();
        double expected = 29.99;
        Assert.assertEquals(actual,expected,0.001);
    }
    @Test
    public void verifyBackToProducts(){
        pdpage.ClickProduct("Sauce Labs Backpack");
        pdpage.BackToProducts();
        String actual = pdpage.getUrl();
        Assert.assertTrue(actual.contains("inventory.html"));
    }
}