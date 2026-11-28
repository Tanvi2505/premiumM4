package DwsTestClass;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import Annotations.DwsBase;

public class HomePage extends DwsBase {

    @Test
    public void verifyUrl() {
        Assert.assertTrue(driver.getCurrentUrl().contains("demowebshop"));
    }

    @Test
    public void verifyRegisterLink() {
        boolean result = driver.findElement(By.linkText("Register")).isDisplayed();
        Assert.assertTrue(result, "Register link should be displayed");
    }

    @Test
    public void verifyLoginLink() {
        boolean result = driver.findElement(By.linkText("Log in")).isDisplayed();
        Assert.assertTrue(result, "Login link should be displayed");
    }

    @Test
    public void verifyShoppingCartLink() {
        boolean result = driver.findElement(By.linkText("Shopping cart")).isDisplayed();
        Assert.assertTrue(result, "Shopping cart link should be displayed");
    }
}