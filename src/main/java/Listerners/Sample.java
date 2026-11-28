package Listerners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import Annotations.DwsBaseDataProvider;


public class Sample extends DwsBaseDataProvider implements ITestListener{
	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("onTestStart",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("onTestSuccess",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		WebDriver driver = DwsBaseDataProvider.driver;
		try {
			Thread.sleep(1000);
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		Reporter.log("onTestFailure",true);
		TakesScreenshot ts = (TakesScreenshot)driver;
		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resources\\"+name+date+".png");
		try {
			FileHandler.copy(from,to);
			Thread.sleep(1000);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("onTestSkipped",true);
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
	}
}
