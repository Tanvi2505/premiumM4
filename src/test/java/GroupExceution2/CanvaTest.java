package GroupExceution2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CanvaTest {
    @Test(groups = "smoke")
    public void openAndCloseCanva() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.canva.com");
        driver.quit();
    }
}
