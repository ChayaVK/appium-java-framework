package com.qamadeeasy.testng.ch10;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class ParallelTest {

    // #region threadlocal
    private static final ThreadLocal<IOSDriver> DRIVER = new ThreadLocal<>();

    private IOSDriver driver() {
        return DRIVER.get();                       // the session belonging to THIS thread
    }

    @Parameters({"deviceName", "wdaPort"})
    @BeforeMethod
    public void start(String deviceName, String wdaPort) throws Exception {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName(deviceName)                      // a different simulator
                .setWdaLocalPort(Integer.parseInt(wdaPort))     // a different port
                .setDerivedDataPath("/tmp/wda-" + wdaPort)      // its own WDA build folder
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                .setWdaLaunchTimeout(Duration.ofMinutes(5));
        DRIVER.set(new IOSDriver(new URL("http://127.0.0.1:4723"), options));
    }

    @AfterMethod
    public void stop() {
        driver().quit();
        DRIVER.remove();                           // clean up this thread's slot
    }
    // #endregion

    // #region tests
    @Parameters("deviceName")
    @Test
    public void loginWorks(String deviceName) {
        long start = System.currentTimeMillis();
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("username_input"))).sendKeys("qauser");
        driver().findElement(AppiumBy.accessibilityId("password_input"))
                .sendKeys("Pass@123\n");
        driver().findElement(AppiumBy.accessibilityId("login_button")).click();
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("product_count"))).getText();
        System.out.printf("%-17s on %-14s took %5d ms%n", deviceName,
                Thread.currentThread().getName(), System.currentTimeMillis() - start);
        Assert.assertEquals(count, "Showing 10 products");
    }
    // #endregion
}
