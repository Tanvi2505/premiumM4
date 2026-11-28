package MultipleParallelExceutionAtSameTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PinterestTest {
    @Test
    public void openAndClosePinterest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.pinterest.com");
        driver.quit();
    }
}