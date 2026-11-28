package Annotations;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtility {
	 public static String fromProperties(String key) throws IOException {
		 Properties prop = new Properties();
			// create stream between properties and java file
			FileInputStream file = new FileInputStream(".\\src\\test\\resources\\PropertyFile");
			//load stream inside the property file
			prop.load(file);
			return prop.getProperty(key);
	 }
}
