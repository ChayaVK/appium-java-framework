package com.qamadeeasy.learn.ch05;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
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

/** Your first Appium test: open the app on an Android emulator, log in, check the products screen. */
public class FirstAndroidTest {

    private AndroidDriver driver;

    @BeforeMethod
    public void openApp() throws MalformedURLException {
        // 1. Capabilities: which device, which app, which screen to open
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setApp(new File("apps/QAMadeEasyShop.apk").getAbsolutePath())
                .setAppPackage("com.qamadeeasy.shop")
                .setAppActivity(".MainActivity");

        // 2. Start a session on the Appium server: Appium installs and opens the app
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void userCanLogIn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 3. Wait for the login screen, then type the username and password
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("username_input")));
        username.sendKeys("qauser");
        driver.findElement(AppiumBy.accessibilityId("password_input")).sendKeys("Pass@123");

        // 4. Close the on-screen keyboard (if it is open) and tap Login
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
        }
        driver.findElement(AppiumBy.accessibilityId("login_button")).click();

        // 5. Check the result: the products screen shows 10 products
        WebElement count = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("product_count")));
        System.out.println("Products screen says: " + count.getText());
        Assert.assertEquals(count.getText(), "Showing 10 products");
    }

    @AfterMethod
    public void closeApp() {
        // 6. End the session: Appium closes the app
        if (driver != null) {
            driver.quit();
        }
    }
}
