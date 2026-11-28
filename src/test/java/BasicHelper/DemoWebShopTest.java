package BasicHelper;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoWebShopTest {

    WebDriver driver = new ChromeDriver();

    @Test
    public void verifyWebsiteLoaded() {

        driver.manage().window().maximize();

        driver.manage().timeouts()
                
        .implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://demowebshop.tricentis.com/");

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.equals("https://demowebshop.tricentis.com/")) {

            System.out.println("Test Passed: Demo Web Shop website loaded successfully.");

        } else {

            System.out.println("Test Failed: Demo Web Shop website did not load correctly.");
        }

        driver.quit();
    }
}