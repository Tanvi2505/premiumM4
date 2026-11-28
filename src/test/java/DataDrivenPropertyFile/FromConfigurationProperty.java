package DataDrivenPropertyFile;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Annotations.ConfigurationPropertyUtility;

public class FromConfigurationProperty extends ConfigurationPropertyUtility {

    public WebDriver driver;

    String browser;
    String url;
    String username;
    String password;

    @BeforeClass
    public void precondition() throws IOException {
        browser = ConfigurationPropertyUtility.readFile("browser");
        url = ConfigurationPropertyUtility.readFile("url");
        username = ConfigurationPropertyUtility.readFile("username");
        password = ConfigurationPropertyUtility.readFile("password");

        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Target URL not found in property file.");
        }

        // Null-safe string comparisons
        if ("chrome".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--incognito");
            driver = new ChromeDriver(options);
        } else if ("firefox".equalsIgnoreCase(browser)) {
            driver = new FirefoxDriver();
        } else if ("edge".equalsIgnoreCase(browser)) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    @BeforeMethod
    public void login() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(username != null ? username : "");
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(password != null ? password : "");
        
        // Flexible selector to cover both <input> and <button> login triggers
        driver.findElement(By.cssSelector(".login-button, input[value='Log in']")).click();
    }

    @Test
    public void readFileFrom() {
        System.out.println("Browser: " + browser);
        System.out.println("URL: " + url);
    }

    @AfterMethod
    public void logout() {
        if (!driver.findElements(By.linkText("Log out")).isEmpty()) {
            driver.findElement(By.linkText("Log out")).click();
        }
    }

    @AfterClass
    public void postCondition() {
        if (driver != null) {
            driver.quit();
        }
    }
}