package Annotations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
public class BaseClassAssignment {
    public static WebDriver driver;

   @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void login() {
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("tanvisuryawanshi2505@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Tanvi@2505");
        driver.findElement(By.cssSelector("input.login-button")).click();
    }

    @AfterMethod
    public void logout() {
        driver.findElement(By.className("ico-logout")).click();
        System.out.println("Logout successful");
    }
    
    
    @AfterClass
    public void postCondition() {

        driver.quit();

    }
}
