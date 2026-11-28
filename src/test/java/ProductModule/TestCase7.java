package ProductModule;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority=0)
public class TestCase7 {
	public void spicejet () {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.spicejet.com/");
		 driver.quit();
	}
}