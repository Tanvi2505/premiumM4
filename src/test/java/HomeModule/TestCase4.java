package HomeModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = 0)
public class TestCase4 {
	public void bmw() {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.bmw-bavariamotors.in/test-drive?model=i-series-i7&utm_source=google&utm_medium=cpc&utm_campaign=20729126085&utm_adgroup=158189629667&utm_content=679200323267&utm_term=bmw%20i7&matchtype=b&device=c&network=g&targetid=kwd-300196527497&loc_physical_ms=9062095&gad_source=1&gad_campaignid=20729126085&gbraid=0AAAAADNTw0RMKb7hN1fiYHCITH9gqyRtK&gclid=CjwKCAjwirLWBhBBEiwAlItbEoS7RR4lJfZq5ew5TuxYiPPFMuBeYd9tPOt0DTY2u81yQH3WUcZCthoC8HsQAvD_BwE");
		 driver.quit();
	}
}