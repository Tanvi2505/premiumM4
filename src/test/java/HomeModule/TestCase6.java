package HomeModule;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = 2)
public class TestCase6 {
	public void mercedez() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(
				"https://www.mercedes-benz.co.in/passengercars.html?group=all&subgroup=see-all&view=BODYTYPE&gagcmid=GA_20685282646_153411963263_783430890632&gclsrc=aw.ds&gad_source=1&gad_campaignid=20685282646&gbraid=0AAAAADccPp3Xbu7bmx-IrIbAmBBpNLtp2&gclid=CjwKCAjwirLWBhBBEiwAlItbEuOmBDic3vfXm11SiMEhfwKltNqc2GZUQykzyQp_isMVzz9q0ltC5BoCtR8QAvD_BwE");
		driver.quit();
	}
}