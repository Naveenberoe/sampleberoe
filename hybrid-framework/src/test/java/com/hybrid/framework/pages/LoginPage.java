package com.hybrid.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.hybrid.framework.utils.WaitUtil;

public class LoginPage {

    private final WebDriver driver;
    private final WaitUtil wait;

    private final By username = By.id("email");
    private final By password = By.id("password");
    private final By loginButton =By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver, WaitUtil wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String user, String pass) {
        wait.waitForVisible(username).sendKeys(user);
        wait.waitForVisible(password).sendKeys(pass);
        wait.waitForClickable(loginButton).click();
    }

    public boolean waitForLoginSuccess() {
        return wait.waitForUrlNotContains("/login");
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
