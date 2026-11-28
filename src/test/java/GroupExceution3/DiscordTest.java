package GroupExceution3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DiscordTest {
    @Test(groups = "functional")
    public void openAndCloseDiscord() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://discord.com");
        driver.quit();
    }
}