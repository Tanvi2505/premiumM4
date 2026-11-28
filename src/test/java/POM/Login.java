package POM;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pom.LoginModule;

public class Login {
	@Test
	public void main1() {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		LoginModule log = new LoginModule(driver);
		log.loginlink().click();
		log.username().sendKeys("tanvisuryawanshi2505@gmail.com");
		log.password().sendKeys("Tanvi@2505");
		log.rememberme().click();
		log.loginbutton().click();
	}
}
