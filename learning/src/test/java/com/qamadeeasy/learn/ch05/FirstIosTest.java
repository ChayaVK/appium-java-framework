package com.qamadeeasy.learn.ch05;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/** The same first test on an iPhone simulator. Only the set-up is different. */
public class FirstIosTest {

    private IOSDriver driver;

    @BeforeMethod
    public void openApp() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 16")
                .setApp(new File("apps/QAMadeEasyShop.app").getAbsolutePath())
                .setWdaLaunchTimeout(Duration.ofMinutes(5));   // the first session builds WebDriverAgent
        // Optional: pick one exact simulator by its UDID, for example -Dudid=E60E0F56-...
        String udid = System.getProperty("udid");
        if (udid != null && !udid.isEmpty()) {
            options.setUdid(udid);
        }
        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void userCanLogIn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("username_input")));
        username.sendKeys("qauser");
        // "\n" presses the keyboard's Done key, which also closes the keyboard on iOS
        driver.findElement(AppiumBy.accessibilityId("password_input")).sendKeys("Pass@123\n");
        driver.findElement(AppiumBy.accessibilityId("login_button")).click();

        WebElement count = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("product_count")));
        System.out.println("Products screen says: " + count.getText());
        Assert.assertEquals(count.getText(), "Showing 10 products");
    }

    @AfterMethod
    public void closeApp() {
        if (driver != null) {
            driver.quit();
        }
    }
}
