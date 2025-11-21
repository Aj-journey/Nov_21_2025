package UtilityLayer;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import BaseLayer.BaseClass;

public class PropertyReader extends BaseClass{

	public static String getProperty(String KeyName) throws IOException
	{
		Properties prop= new Properties();
		
		String path=System.getProperty("user.dir")+"/src/main/java/ConfigurationLayer/config.properties";
		
		try {
			FileInputStream fis = new FileInputStream(path);
			prop.load(fis);
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		
		return prop.getProperty(KeyName);
	}
}
