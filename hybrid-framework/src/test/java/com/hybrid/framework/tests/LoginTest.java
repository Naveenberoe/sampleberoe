package com.hybrid.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hybrid.framework.base.BaseTest;
import com.hybrid.framework.dataproviders.TestDataProvider;
import com.hybrid.framework.listeners.TestListener;
import com.hybrid.framework.pages.LoginPage;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

        @Test(dataProvider = "loginCsvData", dataProviderClass = TestDataProvider.class)
    public void verifyLoginWithCsvData(String username, String password) {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login(username, password);
        loginPage.waitForLoginSuccess();

        Assert.assertTrue(loginPage.currentUrl().contains("staging"),
            "Login failed for user: " + username);
        }
}
