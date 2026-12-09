package com.qamadeeasy.testng.ch09;

import com.qamadeeasy.testng.common.AppSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

// #region use
@Listeners(ScreenshotListener.class)
public class ListenerDemoTest implements HasDriver {

    private AppiumDriver driver;

    @Override
    public AppiumDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void start() {
        driver = AppSession.start();
    }

    @Test
    public void loginScreenHasButton() {
        Reporter.log("Looking for the Login button", true);   // true = also print it
        Assert.assertTrue(driver.findElement(AppiumBy.accessibilityId("login_button"))
                .isDisplayed());
    }

    @Test
    public void wrongTitle() {
        String title = driver.findElement(AppiumBy.accessibilityId("login_title"))
                .getText();
        Assert.assertEquals(title, "Sign in to QAMadeEasy");
    }

    @AfterMethod
    public void stop() {
        driver.quit();
    }
}
// #endregion
