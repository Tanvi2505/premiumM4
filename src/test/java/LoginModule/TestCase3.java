package LoginModule;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = 2)
public class TestCase3 {
	public void java() {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("");
		 driver.quit();
	}
}