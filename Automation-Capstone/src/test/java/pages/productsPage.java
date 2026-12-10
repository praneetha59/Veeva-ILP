package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class productsPage {
    WebDriver driver;
    public productsPage(WebDriver driver){
        this.driver=driver;
    }
    public String getUrl(){
        String url = driver.getCurrentUrl();
        return url;
    }
    public boolean isProductsHeadingDisplayed(){
        boolean status = driver.findElement(By.xpath("//span[@class='title']")).isDisplayed();
        return status;
    }

    public int ProductCount(){
        List<WebElement> l = driver.findElements(By.xpath("//div[@class='inventory_item']"));
        int count = l.size();
        return count;
    }
   public void sortProducts(String sortOption){
       WebElement dropdown = driver.findElement(By.xpath("//select[@aria-label='Sort products']"));
       Select s = new Select(dropdown);
       s.selectByVisibleText(sortOption);
   }
   public List<String> getProductNames(){
        List<WebElement> productnames = driver.findElements(By.xpath("//div[@class='inventory_item_name']"));
        List<String> names = new ArrayList<>();
        for(WebElement nam:productnames){
            names.add(nam.getText());
        }
        return names;
   }

    public List<Double> getProductPrices() {
        List<WebElement> prices = driver.findElements(By.xpath("//div[@class='inventory_item_price']"));
        List<Double> price = new ArrayList<>();
        for (WebElement pri : prices) {
            String text = pri.getText();
            String value = text.replace("$", "");
            double amount = Double.parseDouble(value);
            price.add(amount);
        }
        return price;
    }

    public void ClickProduct(String productName){
        List<WebElement> l = driver.findElements(By.xpath("//div[@class='inventory_item_name']"));
        for(WebElement wi : l){
            String names = wi.getText();
            if (names.equals(productName)){
                wi.click();
                break;
            }
        }
    }

    public String getProductName() {
        String name = driver.findElement(By.xpath("//div[contains(@class,'inventory_details_name')]")).getText();
        return name;
    }
    public double getProductPrice() {
        String price = driver.findElement(By.xpath("//div[@class='inventory_details_price']")).getText();
        String value = price.replace("$", "");
        return Double.parseDouble(value);
    }
    public void BackToProducts(){
        driver.findElement(By.xpath("//button[@id='back-to-products']")).click();
    }




}
