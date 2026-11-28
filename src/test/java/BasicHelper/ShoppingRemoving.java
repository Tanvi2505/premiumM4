package BasicHelper;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ShoppingRemoving {

    WebDriver driver;

    String email = "tanvisuryawanshi2505@gmail.com";
    String password = "Tanvi@2505";

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test(priority = 0)
    public void verifyUrlIsAccessible() {

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.equals("https://demowebshop.tricentis.com/")) {
            System.out.println("TC_001 Passed: URL loaded successfully.");
        } else {
            System.out.println("TC_001 Failed: URL mismatch.");
        }
    }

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
            System.out.println("here Login link is visible.");
        } else {
            System.out.println("Login link is not visible.");
        }
    }

//  Verify Shopping Cart link is visible
    @Test(priority = 3)
    public void verifyShoppingCartLinkVisible() {

        WebElement cartLink =
                driver.findElement(By.className("ico-cart"));

        if (cartLink.isDisplayed()) {
            System.out.println(" Shopping Cart link is visible.");
        } else {
            System.out.println("here Shopping Cart link is not visible.");
        }
    }

//  Verify Wishlist link is visible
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

//  Verify Login link is enabled
    @Test(priority = 5)
    public void verifyLoginLinkEnabled() {

        WebElement loginLink =
                driver.findElement(By.className("ico-login"));

        if (loginLink.isEnabled()) {
            System.out.println("TC Login link is enabled.");
        } else {
            System.out.println("T Login link is disabled.");
        }
    }

//  Verify Login with invalid credentials
    @Test(priority = 6)
    public void verifyLoginInvalidCredentials() {

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email"))
              .sendKeys("pooja@gmail.com");

        driver.findElement(By.id("Password"))
              .sendKeys("pooja@123");

        driver.findElement(
                By.cssSelector("input.button-1.login-button"))
              .click();

        WebElement errorMessage =
                driver.findElement(By.className("error"));

        if (errorMessage.isDisplayed()) {
            System.out.println(
                    " Error message displayed for invalid credentials.");
        } else {
            System.out.println(
                    " Error message not displayed.");
        }

        // Go back to home page
        driver.get("https://demowebshop.tricentis.com/");
    }

//  Verify Login with valid credentials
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
                    "here User logged in successfully.");
        } else {
            System.out.println(
                    " User login failed.");
        }
    }

    @Test(priority = 8, dependsOnMethods = {"verifyLoginValidCredentials"})
    public void verifyAddLaptopToCart() {
// Search for laptop
        driver.findElement(By.id("small-searchterms"))
              .sendKeys("14.1-inch Laptop");

        driver.findElement(
                By.cssSelector("input.button-1.search-box-button"))
              .click();

// Select 14.1-inch Laptop
        driver.findElement(
                By.linkText("14.1-inch Laptop"))
              .click();

// Add to cart
        driver.findElement(
                By.cssSelector("input[value='Add to cart']"))
              .click();

 // Open shopping cart
        driver.findElement(By.className("ico-cart")).click();

// Verify product is in cart
        WebElement cartProduct =
                driver.findElement(By.linkText("14.1-inch Laptop"));

        if (cartProduct.isDisplayed()) {
            System.out.println(
                    " Laptop added to cart successfully.");
        } else {
            System.out.println(
                    "here  Laptop not found in cart.");
        }
    }

//  Verify removing 14.1-inch Laptop from Shopping Cart
    @Test(priority = 9, dependsOnMethods = {"verifyAddLaptopToCart"})
    public void verifyRemoveLaptopFromCart() {

 // Select remove checkbox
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

// Click Update Shopping Cart
        driver.findElement(By.name("updatecart")).click();

 // Verify cart is empty
        	WebElement cartStatus =
                driver.findElement(By.className("order-summary-content"));

        if (cartStatus.getText().contains("Your Shopping Cart is empty!")) {
            System.out.println(
                    " Laptop removed from cart successfully.");
        } else {
            System.out.println(
                    " Laptop was not removed from cart.");
        }
        driver.quit();
    }

    // Close browser after all test cases
//    
//    driver.close();
}