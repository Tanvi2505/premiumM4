package BasicHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginLink {
	@Test
	public void LoginLink() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        
        WebElement login = driver.findElement(By.linkText("login"));
        
        if(login.isDisplayed()) {
        	System.out.println("login successfully");
        }else {
        	System.out.println("login is not successfully");
        }
        driver.quit();
		
		
	}
	

}
