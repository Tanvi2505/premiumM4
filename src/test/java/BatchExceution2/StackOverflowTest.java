package BatchExceution2;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class StackOverflowTest {
    @Test
    public void openAndCloseStackOverflow() {
     
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://stackoverflow.com");

        driver.quit(); // Closes the browser
    }
}