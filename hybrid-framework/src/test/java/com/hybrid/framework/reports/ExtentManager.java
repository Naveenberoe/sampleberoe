package com.hybrid.framework.reports;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentManager() {
    }

    public static synchronized void initReport() {
        if (extentReports != null) {
            return;
        }

        Path reportDir = Paths.get("test-output", "extent-report");
        try {
            Files.createDirectories(reportDir);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create report directory", e);
        }

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportDir.resolve("index.html").toString());
        sparkReporter.config().setDocumentTitle("Hybrid Framework Report");
        sparkReporter.config().setReportName("Automation Execution Results");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Framework", "Selenium Java TestNG Hybrid");
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            initReport();
        }
        return extentReports;
    }

    public static void setTest(ExtentTest extentTest) {
        TEST.set(extentTest);
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    public static void unloadTest() {
        TEST.remove();
    }

    public static synchronized void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
