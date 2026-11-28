package ParallelExceution;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class RedditTest {
    @Test
    public void openAndCloseReddit() {
        
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.reddit.com");

        driver.quit(); // Closes the browser
    }
}