package ParallelExceution;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class AmazonTest {
    @Test
    public void openAndCloseAmazon() {
        
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.com");

        driver.quit(); // Closes the browser
    }
}