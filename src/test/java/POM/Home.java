package POM;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pom.HomeModule;

public class Home {
	@Test
	public void main2(){
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		HomeModule home = new HomeModule(driver);
		home.register1().click();
		home.login().click();
		home.cart().click();
		home.wishlist().click();
		home.weblogo().click();
		home.radio1().click();
		home.radio2().click();
		home.radio3().click();
		home.radio4().click();
		home.books().click();
		home.computers().click();
		home.electronics().click();
		home.shoes().click();
		home.digital().click();
		home.jewelry().click();
		home.gift().click();
		home.weblogo().click();
		home.cart_button1().click();
		home.weblogo().click();
		home.cart_button2().click();
		home.weblogo().click();
//		home.cart_button3().click();
//		home.weblogo().click();
		home.cart_button4().click();
		home.weblogo().click();
		home.cart_button5().click();
		home.weblogo().click();
		home.cart_button6().click();
		home.weblogo().click();
		
		
	}
}
