package HomeModule;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = 1)
public class TestCase5 {
	public void audi() {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.audi.in/en/models/?channelId=2989&utm_source=Search&utm_medium=AllModels&utm_term=Mixed&utm_content=P1+P2&utm_campaign=20176349_PHD_Audi_India_Always_On_Performance_Campaign_Search_AllModels_P1+P2&gad_source=1&gad_campaignid=22428945094&gbraid=0AAAAADrkWbFnUHkWlGTuCrWRbnRmiYCpS&gclid=CjwKCAjwirLWBhBBEiwAlItbEpn3TeUR8KQf0NwWK9rSWZFBCkMBhrca6_Cm-Pb8WG_nRn9VdvDQiRoCoiwQAvD_BwE");
		 driver.quit();
	}
}