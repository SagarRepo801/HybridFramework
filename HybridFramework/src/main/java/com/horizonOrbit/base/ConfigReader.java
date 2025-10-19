package com.horizonOrbit.base;


import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	 private static Properties prop = new Properties();
	    static {
	        try {
	        	String currentWorkingDirectory = System.getProperty("user.dir");
	            FileInputStream fis = new FileInputStream(currentWorkingDirectory+"/src/main/resources/config.properties");
	            prop.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	            System.err.println("Error loading properties file: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
	    public static String get(String key) {
	        return prop.getProperty(key);
	    }
}
