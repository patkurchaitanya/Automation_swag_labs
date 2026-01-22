package com.Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadingdataFrompropertyFile {

	public String givenpropertydata(String key) throws IOException {
		
		try
		{
		
			FileInputStream fis = new FileInputStream("./src/test/resources/com/commonData/Swaglab.propertis");
			
			Properties property = new Properties();
			
			property.load(fis);
			
	String value 	=	property.getProperty(key);
	return value;
			
		}
		catch (FileNotFoundException e) {
		e.printStackTrace();	
			
		}
		catch(IOException e){
			
			e.printStackTrace();
		}
		
		return null;
	}
	
}
