package AsserationMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HardandSoft {
	
	public void hard() throws InterruptedException{
		
		
		WebDriver driver=null;
		//assertNull
		assertNull(driver,"driver has data");
		System.out.println("driver has data");
		String name1="JAVA",name2="JAVA";
		System.out.println("Equals Method: ");
		assertEquals(name1,name2);
		System.out.println("both are equals");
		
		
		String NotExpected_url="https://demowebshop.tricentis.com//login";
		WebDriver driver11=new ChromeDriver();
		driver11.manage().window().maximize();
		driver11.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_url=driver11.getCurrentUrl();
		assertNotEquals(actual_url,NotExpected_url,"Assertion fail due to data miss match");
		System.out.println("Iam in dws home page");
		
		
		//assertTrue and false
		WebElement good=driver11.findElement(By.id("pollanswers-2"));
		//positive test cases using Assertionfalse
		assertTrue(!(good.isSelected()),"good is seleced");
		System.out.println("good is not selected ");
		good.click();
		Thread.sleep(2000);
		assertTrue(good.isSelected(),"good is seleced");
		System.out.println("good is not selected ");
		
	}
}