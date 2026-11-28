package BasicHelper;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WishLink {

    @Test
    public void verifyWishLink() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");

       
        WebElement wishLink = driver.findElement(
                By.partialLinkText("Wishlist"));

        if (wishLink.isDisplayed()) {
            System.out.println("Wishlist link is present in the header section");
        } else {
            System.out.println("Wishlist link is not present");
        }

        
        driver.quit();
    }
}