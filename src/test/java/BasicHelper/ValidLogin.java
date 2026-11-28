package BasicHelper;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ValidLogin {

    @Test(priority = 1)
    public void verifyValidLogin() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email"))
                .sendKeys("suryawanshitanvi2505@gmail.com");

        driver.findElement(By.id("Password"))
                .sendKeys("Tanvi@2505");

        driver.findElement(By.cssSelector("input[value='Log in']")).click();

        WebElement logout = driver.findElement(By.linkText("Log out"));

        if (logout.isDisplayed()) {
            System.out.println("Login successfully");
        } else {
            System.out.println("Login not successfully");
        }
        

        driver.quit();
    }
}