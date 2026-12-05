package com.qamadeeasy.interview;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

/** Episode 42: one driver per thread, one device per <test> block (see parallel.xml). */
public class ParallelTests {

    // --- Episode 42 code ---
    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    public static AppiumDriver driver() {
        return DRIVER.get();
    }
    // ---

    @BeforeMethod
    @Parameters({"udid", "systemPort"})
    public void start(String udid, String systemPort) {
        UiAutomator2Options options = InterviewBase.androidOptions()
                .setUdid(udid)
                .setSystemPort(Integer.parseInt(systemPort));
        DRIVER.set(new AndroidDriver(InterviewBase.serverUrl(), options));
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        if (driver() != null) {
            driver().quit();
            DRIVER.remove();
        }
    }

    @Test
    public void ep42_loginOnEachDevice() {
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("username_input"))).sendKeys("qauser");
        driver().findElement(AppiumBy.accessibilityId("password_input")).sendKeys("Pass@123");
        if (((AndroidDriver) driver()).isKeyboardShown()) ((AndroidDriver) driver()).hideKeyboard();
        driver().findElement(AppiumBy.accessibilityId("login_button")).click();
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("product_count"))).getText();
        System.out.println(Thread.currentThread().getName() + " on " + driver().getCapabilities().getCapability("appium:udid") + ": " + count);
        Assert.assertTrue(count.startsWith("Showing"));
    }
}
