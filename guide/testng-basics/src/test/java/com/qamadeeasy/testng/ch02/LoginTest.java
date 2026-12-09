package com.qamadeeasy.testng.ch02;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class LoginTest {

    AndroidDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void startApp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath());
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void validLoginOpensProducts() {
        login("qauser", "Pass@123");
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("product_count"))).getText();
        Assert.assertEquals(count, "Showing 10 products");
    }

    @Test
    public void lockedUserSeesError() {
        login("lockeduser", "Pass@123");
        String error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("login_error"))).getText();
        Assert.assertTrue(error.toLowerCase().contains("locked"), "Error was: " + error);
    }

    private void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("username_input"))).sendKeys(username);
        driver.findElement(AppiumBy.accessibilityId("password_input")).sendKeys(password);
        driver.hideKeyboard();
        driver.findElement(AppiumBy.accessibilityId("login_button")).click();
    }

    @AfterMethod
    public void closeApp() {
        driver.quit();
    }
}
