package BasicHelper;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RegisterPageVisible {
	@Test
	public void verifyRegisterLink(){
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	WebElement Register=driver.findElement(By.linkText("Register"));
	
	if(Register.isDisplayed()) {
		System.out.println("Register link is Displayed");
	}else {
		System.out.println("Register is not displayed");
	}
	driver.quit();
	
	}

}