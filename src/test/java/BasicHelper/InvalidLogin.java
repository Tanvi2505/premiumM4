package BasicHelper;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvalidLogin {
	@Test(priority = 1)
    public void verifyInvalidLogin() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
        .implicitlyWait(Duration.ofSeconds(25));
        
        	driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Log in")).click();
        
        driver.findElement(By.id("Email")).sendKeys("pooja@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Puja@123");
        driver.findElement(By.cssSelector("input[value='Log in']")).click();

        	WebElement error = driver.findElement(
                
        		By.cssSelector("errors"));

        if(error.isDisplayed()) {
        	System.out.println("Eroor display successfully");
        }else {
        	System.out.println("Errormsg  not display successfully");
        }

        driver.quit();
	}

}