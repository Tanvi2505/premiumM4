package MultipleBatchExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SpotifyTest {
    @Test
    public void openAndCloseSpotify() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.spotify.com");
        driver.quit();
    }
}