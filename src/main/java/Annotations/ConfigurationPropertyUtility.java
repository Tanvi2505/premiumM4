package Annotations;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationPropertyUtility {
	public static String readFile(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(".\\src\\test\\resources\\PropertyFile");
		prop.load(file);
		return prop.getProperty(key);	
	}
}

