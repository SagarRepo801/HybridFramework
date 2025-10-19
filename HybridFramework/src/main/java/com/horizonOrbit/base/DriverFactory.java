package com.horizonOrbit.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	 private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	    public static WebDriver initDriver(String browser) {
	        if (browser == null) browser = "chrome";
	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            tlDriver.set(new ChromeDriver());
	        }
	        // add firefox, edge etc.
	        return tlDriver.get();
	    }

	    public static WebDriver getDriver() {
	        return tlDriver.get();
	    }

	    public static void quitDriver() {
	        if (tlDriver.get() != null) {
	            tlDriver.get().quit();
	            tlDriver.remove();
	        }
	    }

}
