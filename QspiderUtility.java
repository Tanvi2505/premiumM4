package DataDrivenPropertyFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class QspiderUtility {

@Test

public void ReadFromFile() throws IOException{
	// create object for properties
	Properties prop = new Properties();
	// create stream between properties and java file
	FileInputStream file = new FileInputStream(".\\src\\test\\resources\\WebElementFile");
	//load stream inside the property file
	prop.load(file);
	String browser = prop.getProperty("browser");
	System.out.println(browser);
	System.out.println(prop.getProperty("url"));// here if we pass wrong value it will give null
}

}