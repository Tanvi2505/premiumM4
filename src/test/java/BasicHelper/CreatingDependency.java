package BasicHelper;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
	
public class CreatingDependency {
	
	@Test (priority=2, dependsOnMethods = {"hercules","hondaHornet"})
	public void tataNano() {
		
		System.out.println(" i am Nano");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("");
		
	}
	@Test (priority=0,timeOut=4000)
	public void hercules() { 
		System.out.println(" i am hercules");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://hercules.in/");
		
	}
	@Test(priority=1)
	public void hondaHornet() {
		System.out.println(" i am hondaHornet");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.honda2wheelersindia.com/motorcycle/hornet-2-0");
		
	}

}