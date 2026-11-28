package BatchExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GitHubTest {
    @Test
    public void openAndCloseGitHub() {
       
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.github.com");

        driver.quit(); // Closes the browser
    }
}