package com.training.ducat.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyLoader 
{
	private static InputStream is;
	private static final Properties props;
	
	static {
		props=new Properties();
		loadProperties();
	}
	private static void loadProperties()
	{
		try {
			is=new FileInputStream("application.properties");
			props.load(is);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public static String getProperty(String key)
	{
		return props.getProperty(key);
	}
}
