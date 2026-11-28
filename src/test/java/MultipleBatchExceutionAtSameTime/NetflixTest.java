package MultipleBatchExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NetflixTest {
    @Test
    public void openAndCloseNetflix() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.netflix.com");
        driver.quit();
    }
}