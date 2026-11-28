package ParallelExceution3;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class XTest {
    @Test
    public void openAndCloseX() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.x.com");
        driver.quit();
    }
}