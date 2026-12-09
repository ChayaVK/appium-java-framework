package com.qamadeeasy.testng.ch11;

import com.qamadeeasy.testng.common.AppSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

// #region base
public abstract class BaseTest {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    protected AppiumDriver driver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void startApp() {
        DRIVER.set(AppSession.start());       // a fresh app for every test: no leftovers
    }

    @AfterMethod(alwaysRun = true)
    public void stopApp() {
        if (driver() != null) {
            driver().quit();
            DRIVER.remove();
        }
    }

    // --- small helpers that every test class shares ---
    protected static By id(String accessibilityId) {
        return AppiumBy.accessibilityId(accessibilityId);
    }

    protected WebElement waitFor(String accessibilityId) {
        return new WebDriverWait(driver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(id(accessibilityId)));
    }

    protected void tap(String accessibilityId) {
        new WebDriverWait(driver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(id(accessibilityId)))
                .click();
    }

    protected void type(String accessibilityId, String text) {
        WebElement box = waitFor(accessibilityId);
        box.clear();
        AppSession.type(driver(), box, text);   // types, then closes the keyboard
    }

    protected void login(String username, String password) {
        type("username_input", username);
        type("password_input", password);
        tap("login_button");
    }

    protected void loginAsQaUser() {
        login("qauser", "Pass@123");
        waitFor("product_count");
    }

    protected static int rupees(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
// #endregion
