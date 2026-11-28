package ParallelExceution2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LinkedInTest {
    @Test
    public void openAndCloseLinkedIn() {
     
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.linkedin.com");

        driver.quit(); // Closes the browser
    }
}