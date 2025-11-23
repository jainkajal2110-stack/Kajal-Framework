package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyfileUtility {

	public String getDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis =new FileInputStream("C:\\Users\\H530631\\Desktop\\Selenium.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value =prop.getProperty(key);
		return value;
		
		
	}
	
	
}
