package com.horizonOrbit.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class TestBase {

	protected static WebDriver driver;
	
	

    

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.get("browser"); // from config.properties
        driver = DriverFactory.initDriver(browser);
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

	public static WebDriver getDriver() {
		// TODO Auto-generated method stub
		return driver;
	}
	
}
