package GroupExceution2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DuckDuckGoTest {
    @Test(groups = "smoke")
    public void openAndCloseDuckDuckGo() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://duckduckgo.com");
        driver.quit();
    }
}