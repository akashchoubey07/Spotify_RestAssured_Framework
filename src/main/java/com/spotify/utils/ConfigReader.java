package com.spotify.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	public static String getProperty(String ProToBeRead) throws IOException {
		
		//String path="/src/test/resources/Config.properties";
		String path = System.getProperty("user.dir") + "\\src\\test\\resources\\Config.properties";
		
		FileInputStream fs=new FileInputStream(path);
		
		Properties ps=new Properties();
		ps.load(fs);
		
		String Data=ps.getProperty(ProToBeRead);
		
		return Data;
	}

}
