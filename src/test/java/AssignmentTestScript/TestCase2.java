package AssignmentTestScript;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Annotations.BaseClassAssignment;

public class TestCase2 extends BaseClassAssignment {

    @Test
    public void verifyDWSPage() throws InterruptedException {

        String url = driver.getCurrentUrl();
        if (url.contains("demowebshop.tricentis.com")) {
            System.out.println("URL verified successfully");
        } else {
            System.out.println("URL verification failed");
        }

        JavascriptExecutor js =(JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

     
        String fb = driver.findElement(By.linkText("Facebook")).getAttribute("href");
        driver.navigate().to(fb);
        Thread.sleep(2000);
        driver.navigate().back();

        String twitter = driver.findElement(By.linkText("Twitter")).getAttribute("href");
        driver.navigate().to(twitter);
        Thread.sleep(2000);
        driver.navigate().back();
        

        String rss = driver.findElement(By.linkText("RSS")).getAttribute("href");
        driver.navigate().to(rss);
        Thread.sleep(2000);
        driver.navigate().back();

        String yt = driver.findElement(By.linkText("YouTube")).getAttribute("href");
        driver.navigate().to(yt);
        Thread.sleep(2000);
        driver.navigate().back();

       
        String gp = driver.findElement(By.linkText("Google+")).getAttribute("href");
        driver.navigate().to(gp);
        Thread.sleep(2000);
        driver.navigate().back();
    
       
//        driver.findElement(By.linkText("Facebook")).click();
//        driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
//
//        driver.findElement(By.name("firstname")).sendKeys("Tanvi");
//        driver.findElement(By.name("lastname")).sendKeys("Suryawanshi");
//        driver.findElement(By.name("reg_email__")).sendKeys("tanvi@gmail.com");
//        driver.findElement(By.name("reg_passwd__")).sendKeys("Tanvi@2505");
//
//        System.out.println("Facebook details entered");
    }
}
