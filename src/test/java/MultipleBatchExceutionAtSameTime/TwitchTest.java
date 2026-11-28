package MultipleBatchExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TwitchTest {
    @Test
    public void openAndCloseTwitch() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.twitch.tv");
        driver.quit();
    }
}