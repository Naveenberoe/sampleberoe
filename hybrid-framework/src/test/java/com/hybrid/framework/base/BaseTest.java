package com.hybrid.framework.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.hybrid.framework.factory.DriverFactory;
import com.hybrid.framework.utils.ConfigReader;
import com.hybrid.framework.utils.WaitUtil;

public class BaseTest {

    protected WebDriver driver;
    protected WaitUtil wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        int implicitWaitSeconds = ConfigReader.getInt("implicitWaitSeconds");
        int explicitWaitSeconds = ConfigReader.getInt("explicitWaitSeconds");

        DriverFactory.createDriver(browser, headless, Duration.ofSeconds(implicitWaitSeconds));
        driver = DriverFactory.getDriver();
        wait = new WaitUtil(driver, explicitWaitSeconds);
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
