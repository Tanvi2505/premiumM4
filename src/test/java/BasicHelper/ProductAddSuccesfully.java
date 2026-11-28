package BasicHelper;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductAddSuccesfully {
	
	    WebDriver driver;

	    String email = "suryawanshitanvi2505@gmail.com";
	    String password = "Tanvi@2505";

	
//	    @BeforeClass
	    public void setUp() {

	        driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts()
	        .implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://demowebshop.tricentis.com/");
	    }

	    
	    @Test(priority = 0)
	    public void verifyUrlIsAccessible() {

	        String currentUrl = driver.getCurrentUrl();

	        if (currentUrl.equals("https://demowebshop.tricentis.com/")) {
	            System.out.println(" URL loaded successfully.");
	        } else {
	            System.out.println("URL mismatch.");
	        }
	    }
// Verify Register link
	    @Test(priority = 1)
	    public void verifyRegisterLinkVisible() {

	        WebElement registerLink =
	                driver.findElement(By.className("ico-register"));

	        if (registerLink.isDisplayed()) {
	            System.out.println(" Register link is visible.");
	        } else {
	            System.out.println("here Register link is not visible.");
	        }
	    }
//  Verify Login link is visible
	    @Test(priority = 2)
	    public void verifyLoginLinkVisible() {

	        WebElement loginLink =
	                driver.findElement(By.className("ico-login"));

	        if (loginLink.isDisplayed()) {
	            System.out.println(" Login link is visible.");
	        } else {
	            System.out.println(" Login link is not visible.");
	        }
	    }
//  Verify Shopping Cart link is visible or not
	    @Test(priority = 3)
	    public void verifyShoppingCartLinkVisible() {

	        WebElement cartLink =
	                driver.findElement(By.className("ico-cart"));

	        if (cartLink.isDisplayed()) {
	            System.out.println("here Shopping Cart link is visible.");
	        } else {
	            System.out.println("t Shopping Cart link is not visible.");
	        }
	    }

//  Verify Wishlist link is visible or not.................
	    @Test(priority = 4)
	    public void verifyWishlistLinkVisible() {

	        WebElement wishlistLink =
	                driver.findElement(By.className("ico-wishlist"));

	        if (wishlistLink.isDisplayed()) {
	            System.out.println(" Wishlist link is visible.");
	        } else {
	            System.out.println(" Wishlist link is not visible.");
	        }
	    }
//  Verify Login link is enabled or not.............
	    @Test(priority = 5)
	    public void verifyLoginLinkEnabled() {

	        WebElement loginLink =
	                driver.findElement(By.className("ico-login"));

	        if (loginLink.isEnabled()) {
	            System.out.println(" Login link is enabled.");
	        } else {
	            System.out.println(" Login link is disabled.");
	        }
	    }

	    @Test(priority = 7)
	    public void verifyLoginValidCredentials() {

	        driver.findElement(By.className("ico-login")).click();

	        driver.findElement(By.id("Email"))
	              .sendKeys(email);

	        driver.findElement(By.id("Password"))
	              .sendKeys(password);

	        driver.findElement(
	                By.cssSelector("input.button-1.login-button"))
	              .click();

	        WebElement accountInfo =
	                driver.findElement(By.className("account"));

	        if (accountInfo.isDisplayed()) {
	            System.out.println(
	                    " User logged in successfully.");
	        } else {
	            System.out.println(
	                    " User login failed.");
	        }
	    }

	    @Test(priority = 8, dependsOnMethods = {"verifyLoginValidCredentials"})
	    public void verifyAddLaptopToCart() {

	        driver.findElement(By.id("small-searchterms"))
	              .sendKeys("14.1-inch Laptop");

	        driver.findElement(
	                By.cssSelector("input.button-1.search-box-button"))
	              .click();

	        driver.findElement(
	                By.linkText("14.1-inch Laptop"))
	              .click();

	        driver.findElement(
	                By.cssSelector("input[value='Add to cart']"))
	              .click();

	     driver.findElement(By.className("ico-cart")).click();

	        WebElement cartProduct =
	                driver.findElement(By.linkText("14.1-inch Laptop"));

	        if (cartProduct.isDisplayed()) {
	            System.out.println(
	                    " Laptop added to cart successfully.");
	        } else {
	            System.out.println(
	                    " Laptop not found in cart.");
	        }
	    }
	    
	    @Test(priority = 9, dependsOnMethods = {"verifyAddLaptopToCart"})
	    public void verifyRemoveLaptopFromCart() {

	        WebElement removeCheckbox =
	                driver.findElement(By.name("removefromcart"));

	        if (removeCheckbox.isDisplayed()) {
	            removeCheckbox.click();

	            System.out.println(
	                    "Remove checkbox selected successfully.");
	        } else {
	            System.out.println(
	                    "Remove checkbox not found.");
	        }

	        driver.findElement(By.name("updatecart")).click();

	        WebElement cartStatus =
	                driver.findElement(By.className("order"));

	        if (cartStatus.getText().contains(" Shopping Cart is empty!")) {
	            System.out.println(
	                    "dasdLaptop removed from cart successfully.");
	        } else {
	            System.out.println(
	                    " Laptop was not removed from cart.");
	        }
	 driver.quit();
	    
	}

}