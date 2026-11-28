package BasicHelper;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShoppingCart {
	@Test
	public void VriFyShoppingCart() {
	
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        	driver.get("https://demowebshop.tricentis.com/");

       
        	WebElement ShoppingCart = driver.findElement(
                By.partialLinkText("ShoppingCart"));
        
        if(ShoppingCart.isDisplayed()) {
        	System.out.println("Shoping cart is present");
        
		}else {
			System.out.println("Shopping cart is not display");
		}
	}

}