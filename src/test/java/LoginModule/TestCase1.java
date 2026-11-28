package LoginModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = 0)
public class TestCase1 {
	public void royalEnfield() {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.royalenfield.com/in/en/motorcycles/");
		 driver.quit();
	}
}