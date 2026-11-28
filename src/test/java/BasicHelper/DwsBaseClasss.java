package BasicHelper;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DwsBaseClasss {

    public static WebDriver driver = null;
    public static ChromeOptions options = null;

    public static void preCondition() {

    		options = new ChromeOptions();
        options.addArguments("--incognito");

        	String browser = "chrome";

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver(options);
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else if (browser.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
        }
        else {
            System.out.println("Invalid browser name");
            return;
        }

        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }
    public static void login() {

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email"))
              .sendKeys("tanvisuryawanshi2505@gmail.com");

        	driver.findElement(By.id("Password"))
              .sendKeys("Tanvi@2505");

        	driver.findElement(By.cssSelector("input.login-button"))
              .click();
    }

    public static void logout() {

        	driver.findElement(By.className("ico-logout"))
              .click();
    }
    public static void postCondition() {

        driver.quit();
    }
}