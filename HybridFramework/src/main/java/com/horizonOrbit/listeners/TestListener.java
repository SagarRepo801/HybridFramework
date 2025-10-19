package com.horizonOrbit.listeners;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.horizonOrbit.base.TestBase;
import com.horizonOrbit.genrateReports.ExtentManager;
import com.horizonOrbit.genrateReports.ExtentTestManager;
import com.horizonOrbit.utilities.ScreenshotUtils;
import java.io.ByteArrayInputStream;
import io.qameta.allure.Allure;

public class TestListener extends TestBase implements ITestListener,ISuiteListener{
	
	private static final Logger log = LogManager.getLogger(TestListener.class);
    private static final ConcurrentHashMap<String, String> testMetadata = new ConcurrentHashMap<>();
    private static ExtentReports extent = ExtentManager.getExtentReports();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // ============================
    // SUITE LEVEL LISTENERS
    // ============================
    @Override
    public void onStart(ISuite suite) {
        log.info("===== Test Suite Started: " + suite.getName() + " =====");
        ExtentManager.createInstance();
    }

    @Override
    public void onFinish(ISuite suite) {
        log.info("===== Test Suite Finished: " + suite.getName() + " =====");
        ExtentManager.flushReports();
    }

    // ============================
    // TEST LEVEL LISTENERS
    // ============================
    @Override
    public void onStart(ITestContext context) {
        log.info("===== Starting Test: " + context.getName() + " =====");
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("===== Finished Test: " + context.getName() + " =====");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentTestManager.startTest(testName, result.getMethod().getDescription());
        log.info("🚀 Test Started: " + testName);

        // Test Metadata Example
        String browser = System.getProperty("browser", "Chrome");
        String environment = System.getProperty("env", "QA");
        String dataSource = "Excel / JSON / DB";

        testMetadata.put(testName, String.format("Browser: %s | Env: %s | Data: %s", browser, environment, dataSource));
        ExtentTestManager.getTest().assignCategory(browser, environment);
        ExtentTestManager.getTest().info("Test Metadata → " + testMetadata.get(testName));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.info("✅ Test Passed: " + testName);

        ExtentTestManager.getTest().log(Status.PASS, "Test passed successfully.");
        Allure.step("✅ Test Passed: " + testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("❌ Test Failed: " + testName);
        log.error("Reason: " + result.getThrowable());

        WebDriver driver = TestBase.getDriver(); // ThreadLocal-safe WebDriver
        String screenshotPath = ScreenshotUtils.captureScreenshot(driver, testName);

        // Attach to Extent Report
        ExtentTestManager.getTest().fail("Test Failed: " + result.getThrowable());
        ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);

        // Attach to Allure
        byte[] screenshotBytes = ScreenshotUtils.getScreenshotAsBytes(driver);
        Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(screenshotBytes));
        Allure.addAttachment("Stack Trace", new ByteArrayInputStream(
                Arrays.toString(result.getThrowable().getStackTrace()).getBytes()));

        // Capture failed element or action details (if available)
        ExtentTestManager.getTest().info("Failed at: " + result.getMethod().getQualifiedName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.warn("⚠️ Test Skipped: " + testName);

        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        Allure.step("⚠️ Test Skipped: " + testName);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.info("Partial Success: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        onTestFailure(result);
    }

}
