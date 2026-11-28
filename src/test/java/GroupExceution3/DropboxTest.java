package GroupExceution3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DropboxTest {
    @Test(groups = "functional")
    public void openAndCloseDropbox() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.dropbox.com");
        driver.quit();
    }
}