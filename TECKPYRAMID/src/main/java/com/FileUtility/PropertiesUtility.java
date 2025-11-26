package com.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	public String getDataFromPropertiesFile(String key) throws IOException 
	{
		
		FileInputStream fis=new FileInputStream("./configAppData/commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;
	}
	
	

}
