package com.demowebshop.qa.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtility {

	public static String getProperty(String key) throws IOException {

		FileInputStream fis = new FileInputStream("./src/test/resources/propertyFiles/qaConfig.properties");
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(key);

	}
}
