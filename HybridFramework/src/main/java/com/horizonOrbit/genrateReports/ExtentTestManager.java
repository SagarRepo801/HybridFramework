package com.horizonOrbit.genrateReports;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

	 private static Map<Long, ExtentTest> extentTestMap = new ConcurrentHashMap<>();
	    private static ExtentReports extent = ExtentManager.getInstance();

	    public static synchronized ExtentTest startTest(String testName, String description) {
	        ExtentTest test = extent.createTest(testName, description);
	        extentTestMap.put(Thread.currentThread().getId(), test);
	        return test;
	    }

	    public static synchronized ExtentTest getTest() {
	        return extentTestMap.get(Thread.currentThread().getId());
	    }

	    public static synchronized void endTest() {
	        extent.removeTest(extentTestMap.get(Thread.currentThread().getId()));
	    }
}
