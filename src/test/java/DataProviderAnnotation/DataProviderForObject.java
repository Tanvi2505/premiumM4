package DataProviderAnnotation;

import java.util.List; 

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Annotations.BaseClassAssignment;


public class DataProviderForObject extends BaseClassAssignment {

    @DataProvider(name = "products")
    public Object[][] sender() {
        Object[][] obj = new Object[3][1];
        obj[0][0] = "computer";
        obj[1][0] = "laptop";
        obj[2][0] = "gift card";
        return obj;
    }
    
   @DataProvider(name="loginCredentials")
   public Object[][] sender1(){
	   Object[][] obj = new Object[2][2];
	   obj[0][0]="tanvisuryawanshi2505@gmail.com";
	   obj[0][1]="Tanvi@2505";
	   obj[1][0]="tanvisuryawanshi2505@gmail.com";
	   obj[1][1]="Tanvi@2505";
	   return obj;
   }

    @Test(dataProvider = "products")
    public void singleData(String product) throws InterruptedException {
       
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(product, Keys.ENTER);
        
        Thread.sleep(2000);

        List<WebElement> availableProducts = driver.findElements(By.xpath("//div[@class='product-item']"));

        if (availableProducts.size() > 0) {
            Reporter.log(product + " is available", true);
        } else {
            Reporter.log(product + " is not available", true);
        }
    }
}