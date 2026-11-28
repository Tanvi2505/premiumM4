package AssignmentTestScript;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Annotations.BaseClassAssignment;

public class TestCase5 extends BaseClassAssignment {

    @Test
    public void testCase5() throws InterruptedException {

        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("tanvisuryawanshi2505@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Tanvi@2505");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        String parent = driver.getWindowHandle();
        By footerLinks = By.xpath("//div[@class='footer-block follow-us']//a");
        int count = driver.findElements(footerLinks).size();

        for (int i = 0; i < count; i++) {
            List<WebElement> links = driver.findElements(footerLinks);
            WebElement link = links.get(i);
            String name = link.getText();
            link.click();
            Thread.sleep(2000);

            Set<String> windows = driver.getWindowHandles();
            for (String w : windows) {
                if (!w.equals(parent)) {
                    driver.switchTo().window(w);

                    if (name.equalsIgnoreCase("Twitter")) {
                        driver.findElement(By.xpath("//span[text()='Create account']")).click();
                        Thread.sleep(2000);
                        driver.findElement(By.name("name")).sendKeys("Tanvi");
                        driver.findElement(By.name("email")).sendKeys("tanvisuryawanshi2505@gmail.com");
                        new Select(driver.findElement(By.id("SELECTOR_1"))).selectByVisibleText("May");
                        new Select(driver.findElement(By.id("SELECTOR_2"))).selectByVisibleText("25");
                        new Select(driver.findElement(By.id("SELECTOR_3"))).selectByVisibleText("2003");
                    }

                    driver.close();
                    driver.switchTo().window(parent);
                    break;
                }
            }
        }

        driver.findElement(By.linkText("Log out")).click();
    }
}