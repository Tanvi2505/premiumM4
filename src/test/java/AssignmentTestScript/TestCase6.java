package AssignmentTestScript;


import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Annotations.BaseClassAssignment;

public class TestCase6 extends BaseClassAssignment {

    @Test
    public void testCase6() throws InterruptedException {

        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("avdhut27@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("avdhut");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        String parent = driver.getWindowHandle();
        int count = driver.findElements(By.xpath("//div[@class='footer-block follow-us']//a")).size();

        for (int i = 0; i < count; i++) {
            List<WebElement> links = driver.findElements(By.xpath("//div[@class='footer-block follow-us']//a"));
            links.get(i).click();
            Thread.sleep(2000);
        }

        Set<String> windows = driver.getWindowHandles();

        for (String w : windows) {
            if (!w.equals(parent)) {
                driver.switchTo().window(w);

                if (driver.getCurrentUrl().contains("facebook")) {
                    driver.findElement(By.xpath("//a[text()='Create new account']")).click();
                    Thread.sleep(2000);
                } else if (driver.getCurrentUrl().contains("twitter") || driver.getCurrentUrl().contains("x.com")) {
                    driver.findElement(By.xpath("//span[text()='Create account']")).click();
                    Thread.sleep(2000);
                }
            }
        }

        driver.switchTo().window(parent);
        driver.findElement(By.linkText("Log out")).click();

        for (String w : windows) {
            if (!w.equals(parent)) {
                driver.switchTo().window(w);
                driver.close();
            }
        }

        driver.switchTo().window(parent);
    }
}