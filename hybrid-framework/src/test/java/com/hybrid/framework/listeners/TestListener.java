package com.hybrid.framework.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import com.hybrid.framework.factory.DriverFactory;
import com.hybrid.framework.reports.ExtentManager;
import com.hybrid.framework.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.initReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentManager.setTest(ExtentManager.getReporter().createTest(testName));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.pass("Test passed");
        }
        ExtentManager.unloadTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test == null) {
            test = ExtentManager.getReporter().createTest(result.getMethod().getMethodName());
            ExtentManager.setTest(test);
        }

        String screenshot = ScreenshotUtil.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
        test.fail(result.getThrowable());
        if (!screenshot.isBlank()) {
            try {
                test.fail("Failure screenshot",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshot).build());
            } catch (Exception ignored) {
                test.info("Screenshot capture failed");
            }
        }
        ExtentManager.unloadTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.skip("Test skipped: " + result.getThrowable());
        }
        ExtentManager.unloadTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flushReport();
    }
}
