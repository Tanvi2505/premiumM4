package DwsTestClass;

import static org.testng.Assert.fail;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Annotations.DwsBase;
import Annotations.SeleniumUtility;

public class ShoppingCart extends DwsBase {

    @Parameters({"username", "password"})
    @BeforeMethod
    public void setupLogin(String username, String password) {
        login(username, password);
    }

    @Test
    public void tc_009() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Search for item
        WebElement searchField = driver.findElement(By.id("small-searchterms"));
        searchField.sendKeys("14.1-inch Laptop", Keys.ENTER);

        // 2. Add to cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@value='Add to cart']")
        )).click();

        // 3. Wait for confirmation bar
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".bar-notification.success")));

        // 4. Go to cart
        driver.findElement(By.className("ico-cart")).click();

        // 5. Verification
        List<WebElement> items = driver.findElements(
            By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']")
        );

        if (!items.isEmpty()) {
            System.out.println("Product is added successfully and test case is pass");
        } else {
            SeleniumUtility.screenshotFile(driver, "tc_009");
            fail("Product is not added and TestCase Fail");
        }
    }

    @AfterMethod
    public void tearDownLogin() {
        logout();
    }
}