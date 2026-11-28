package AssignmentTestScript;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Annotations.BaseClassAssignment;

public class TestCase4 extends BaseClassAssignment{
    @Test
    public void digitalDownloadTest() {

        driver.get("https://demowebshop.tricentis.com/");

        String url = driver.getCurrentUrl();

        if (url.contains("demowebshop.tricentis.com")) {
            System.out.println("URL verified successfully");
        }
        else {
            System.out.println("URL verification failed");
        }

        driver.findElement(By.linkText("Digital downloads")).click();

        WebElement sortBy = driver.findElement(By.id("products-orderby"));

        Select s1 = new Select(sortBy);

        List<WebElement> sortOptions = s1.getOptions();

        for (WebElement option : sortOptions) {
            System.out.println(option.getText());
        }

        WebElement viewAs = driver.findElement(By.id("products-viewmode"));

        Select s2 = new Select(viewAs);

        List<WebElement> viewOptions = s2.getOptions();

        for (WebElement option : viewOptions) {
            System.out.println(option.getText());
        }

        WebElement display = driver.findElement(By.id("products-pagesize"));

        Select s3 = new Select(display);

        List<WebElement> displayOptions = s3.getOptions();

        for (WebElement option : displayOptions) {
            System.out.println(option.getText());
        }
    }
}
