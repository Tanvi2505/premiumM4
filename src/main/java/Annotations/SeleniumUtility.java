package Annotations;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class SeleniumUtility {

	public static void pressKey(WebDriver driver, Keys key, int count) {
		Actions act = new Actions(driver);
		for (int i = 0; i < count; i++) {
			act.keyDown(key).perform();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			}
		}
	}

	public static void screenshotFile(WebDriver driver, String name) {
		String dynamicName = JavaUtility.dynamicDateAndTime(name);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File snap = ts.getScreenshotAs(OutputType.FILE);
		File path = new File("C:\\Users\\hp\\Documents\\Documents\\" + dynamicName + ".png");
		try {
			FileHandler.copy(snap, path);
		} catch (IOException e) {
		}
	}
}