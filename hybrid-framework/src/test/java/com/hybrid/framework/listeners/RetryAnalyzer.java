package com.hybrid.framework.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.hybrid.framework.utils.ConfigReader;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int currentRetry;
    private final int maxRetryCount;

    public RetryAnalyzer() {
        this.maxRetryCount = ConfigReader.getIntOrDefault("retryCount", 1);
    }

    @Override
    public boolean retry(ITestResult result) {
        if (currentRetry < maxRetryCount) {
            currentRetry++;
            return true;
        }
        return false;
    }
}
