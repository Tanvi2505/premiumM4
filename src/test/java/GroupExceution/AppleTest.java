package GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AppleTest {
    @Test(groups = "smoke")
    public void openAndCloseApple() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.apple.com");
        driver.quit();
    }
}