package BatchExceution2;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class WikipediaTest {
    @Test
    public void openAndCloseWikipedia() {
      
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.wikipedia.org");

        driver.quit(); // Closes the browser
    }
}