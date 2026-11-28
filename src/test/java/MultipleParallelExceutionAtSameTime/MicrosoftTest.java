package MultipleParallelExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MicrosoftTest {
    @Test
    public void openAndCloseMicrosoft() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.microsoft.com");
        driver.quit();
    }
}