package LoginModule;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

    @Test(priority = 1)
    public class TestCase2 {
	public void honda() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(
				"https://www.honda2wheelersindia.com/motorcycle/CB350RS?utm_source=search&utm_medium=cpc&utm_campaign=BW_AO_Awareness_CPC_Search_CB350_RS_May26&utm_term=CB350RS&gad_source=1&gad_campaignid=23886183747&gbraid=0AAAABDyTIuTEoD135zr7IJthsMYmcrvsP&gclid=CjwKCAjwirLWBhBBEiwAlItbElWtKiMlmYH_tNPn945STnWRA12gBm02JeWH6avc5yugDEuxWAhNQRoC2ykQAvD_BwE");
		driver.quit();
	}
}