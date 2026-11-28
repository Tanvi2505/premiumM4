package Annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class DwsBaseDataProvider {
public static WebDriver driver = null;
public static ChromeOptions options = null;
@Parameters({"browser","url"})
@BeforeClass
public void precondition(String browser, String url) {
	options = new ChromeOptions();
    options.addArguments("--incognito");


    if (browser.equalsIgnoreCase("chrome")) {
        driver = new ChromeDriver(options);
    }
    else if (browser.equalsIgnoreCase("firefox")) {
        driver = new FirefoxDriver();
    }
    else if (browser.equalsIgnoreCase("edge")) {
        driver = new EdgeDriver();
    }
    else if (browser.equalsIgnoreCase("safari")) {
        driver = new SafariDriver();
    }
    else {
        driver = new ChromeDriver(options);
    }

    driver.manage().window().maximize();

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    driver.get("url");
}
@Parameters({"username", "password"})
@BeforeMethod(onlyForGroups = "perform")
public void login(String username, String password) {
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("username");
	driver.findElement(By.id("Password")).sendKeys("password");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
}
@AfterMethod(onlyForGroups = "perform")
public void logout() {
	driver.findElement(By.xpath("//a[text()='Log out']")).click();
}
@AfterClass
public static void postCondition() {
	driver.quit();
}
}