package com.qamadeeasy.testng.ch10;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class ParallelTest {

    // #region threadlocal
    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private AndroidDriver driver() {
        return DRIVER.get();                       // the session belonging to THIS thread
    }

    @Parameters({"udid", "systemPort"})
    @BeforeMethod
    public void start(String udid, String systemPort) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(udid)                                       // a different emulator
                .setSystemPort(Integer.parseInt(systemPort))         // a different port
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        DRIVER.set(new AndroidDriver(new URL("http://127.0.0.1:4723"), options));
    }

    @AfterMethod
    public void stop() {
        driver().quit();
        DRIVER.remove();                           // clean up this thread's slot
    }
    // #endregion

    // #region tests
    @Parameters("udid")
    @Test
    public void loginWorks(String udid) {
        long start = System.currentTimeMillis();
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("username_input"))).sendKeys("qauser");
        driver().findElement(AppiumBy.accessibilityId("password_input"))
                .sendKeys("Pass@123");
        driver().hideKeyboard();
        driver().findElement(AppiumBy.accessibilityId("login_button")).click();
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("product_count"))).getText();
        System.out.printf("%-14s on %-26s took %5d ms%n", udid,
                Thread.currentThread().getName(), System.currentTimeMillis() - start);
        Assert.assertEquals(count, "Showing 10 products");
    }
    // #endregion
}
