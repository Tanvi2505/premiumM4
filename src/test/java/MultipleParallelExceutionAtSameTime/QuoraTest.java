package MultipleParallelExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class QuoraTest {
    @Test
    public void openAndCloseQuora() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.quora.com");
        driver.quit();
    }
}
