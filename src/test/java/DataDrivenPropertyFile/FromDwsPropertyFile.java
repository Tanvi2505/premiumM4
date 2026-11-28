package DataDrivenPropertyFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FromDwsPropertyFile {
	 public WebDriver driver;
@Test

public void ReadFromFile() throws IOException{
	// create object for properties
	Properties prop = new Properties();
	// create stream between properties and java file
	FileInputStream file = new FileInputStream(".\\src\\test\\resources\\PropertyFile");
	//load stream inside the property file
	prop.load(file);
	String browser = prop.getProperty("browser");
	System.out.println(browser);
//	System.out.println(prop.getProperty("url"));// here if we pass wrong value it will give null
	String url = prop.getProperty("url");
	String username = prop.getProperty("username");
	String password = prop.getProperty("password");
	
	
	 if (browser.equalsIgnoreCase("chrome")) {
         ChromeOptions options = new ChromeOptions();
         options.addArguments("--incognito");
         driver = new ChromeDriver(options);
     } else if (browser.equalsIgnoreCase("firefox")) {
         driver = new FirefoxDriver();
     } else if (browser.equalsIgnoreCase("edge")) {
         driver = new EdgeDriver();
     } else {
         driver = new ChromeDriver();
     }

     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get(url);
     driver.findElement(By.linkText("Log in")).click();
     driver.findElement(By.id("Email")).clear();
     driver.findElement(By.id("Email")).sendKeys(username);
     driver.findElement(By.id("Password")).clear();
     driver.findElement(By.id("Password")).sendKeys(password);
     driver.findElement(By.cssSelector("input.login-button")).click();
     driver.quit();
 }

}


